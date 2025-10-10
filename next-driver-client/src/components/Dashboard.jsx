'use client';
import { useAuth } from '@/context/AuthContext';
import { useRouter } from 'next/navigation';
import { useEffect, useState } from 'react';
import api from '@/utils/api';

export default function DashboardContent() {
    const { user, logout } = useAuth();
    const router = useRouter();
    const [files, setFiles] = useState([]);
    const [file, setFile] = useState(null);
    const [previewUrl, setPreviewUrl] = useState(null);
    const [previewMime, setPreviewType] = useState(null);
    const [loadingFiles, setLoadingFiles] = useState(false);

    useEffect(() => {
        fetchFiles();
    }, []);

    const fetchFiles = async () => {
        try {
            setLoadingFiles(true);
            const res = await api.get('/api/v1/files');
            setFiles(res.data);
        } catch (err) {
            alert('Failed to load files');
        } finally {
            setLoadingFiles(false);
        }
    };

    const handleFileChange = (e) => {
        const selectedFile = e.target.files[0];
        if (!selectedFile) return;

        const maxSizeMB = 10;
        const fileSizeMB = selectedFile.size / 1024 / 1024; 

        if (fileSizeMB > maxSizeMB) {
            alert(`File is too large. Maximum allowed size is ${maxSizeMB} MB.`);
            e.target.value = null; 
            setFile(null);
            return;
        }

        setFile(selectedFile);
    };

    const handleUpload = async () => {
        if (!file) return alert('Please select a file!');
        const formData = new FormData();
        formData.append('file', file);

        try {
            await api.post('/api/v1/files/file', formData);
            alert('File uploaded successfully!');
            setFile(null);
            fetchFiles();
        } catch (err) {
            console.log(err);
            alert(err.response?.data?.msg || 'File upload failed');
        }
    };

    const handleDelete = async (id) => {
        if (!confirm('Are you sure you want to delete this file?')) return;
        try {
            setLoadingFiles(true);
            await api.delete(`/api/v1/files/${id}`);
            fetchFiles();
        } catch (err) {
            alert('Failed to delete file');
        } finally {
            setLoadingFiles(false);
        }
    };

    const handlePreview = async (f) => {
        try {
            setLoadingFiles(true);
            const userId = user?.id;
            if (!userId) return alert('User ID missing');

            const response = await api.get(`/api/v1/files/${userId}/${f.fileName}`, { responseType: 'blob' });
            const mimeType = response.headers['content-type'];
            const blob = new Blob([response.data], { type: mimeType });
            const fileUrl = URL.createObjectURL(blob);
            setPreviewUrl(fileUrl);
            setPreviewType(mimeType);
        } catch (err) {
            alert('Failed to preview file');
        } finally {
            setLoadingFiles(false);
        }
    };

    return (
        <div className="min-h-screen bg-gray-50 flex flex-col">
            <header className="bg-blue-600 text-white p-4 shadow flex justify-between items-center">
                <h1 className="text-2xl font-bold">Hello, {user?.username || 'User'}</h1>
                <h1 className="text-2xl font-bold">Document Dashboard</h1>
                <button
                    onClick={() => { logout(); router.push('/login'); }}
                    className="bg-red-500 hover:bg-red-600 px-4 py-2 rounded"
                >
                    Logout
                </button>
            </header>

            <main className="flex flex-col flex-grow p-6">
                {/* Upload */}
                <div className="flex justify-between items-start mb-6">
                    <h2 className="text-xl font-semibold mt-2">Uploaded Documents</h2>

                    <div className="flex flex-col w-full max-w-md space-y-2">
                        {/* File Input */}
                        <label className="flex items-center justify-between border-2 border-dashed border-gray-300 rounded-lg px-4 py-3 cursor-pointer hover:border-gray-400 transition-colors bg-gray-50">
                            <span className={`text-gray-500 text-sm truncate ${file ? 'text-gray-700 font-medium' : ''}`}>
                                {file ? file.name : "Choose a file..."}
                            </span>
                            <input
                                type="file"
                                accept=".jpg,.jpeg,.png,.gif,.webp,.mp3,.wav,.ogg,.mp4,.webm,.mkv,.pdf,.doc,.docx"
                                onChange={handleFileChange}
                                className="hidden"
                            />
                        </label>

                        {/* Helper text and button side by side */}
                        <div className="flex items-center justify-between">
                            <p className="text-xs text-gray-400">
                                Allowed file types: Images, Audio, Video, PDF, DOC
                                <br />
                                Size: Must be less than 10 MB
                            </p>
                            <button
                                onClick={async () => {
                                    await handleUpload();
                                    setFile(null); // reset file after upload
                                }}
                                className="w-40 bg-green-600 hover:bg-green-700 text-white px-4 py-2 rounded-lg shadow-sm transition hover:shadow-md disabled:bg-gray-400"

                            >
                                Upload
                            </button>
                        </div>
                    </div>
                </div>

                {/* Table */}
                <div className="overflow-x-auto bg-white shadow-md">
                    <table className="min-w-full border-collapse rounded-lg">
                        <thead className="bg-blue-100">
                            <tr>
                                <th className="p-3 border">Name</th>
                                <th className="p-3 border">Size (MB)</th>
                                <th className="p-3 border">Preview</th>
                                <th className="p-3 border">Action</th>
                            </tr>
                        </thead>
                        <tbody>
                            {loadingFiles ? (
                                <tr>
                                    <td colSpan="4" className="text-center p-4">Loading...</td>
                                </tr>
                            ) : files.length > 0 ? (
                                files.map(f => (
                                    <tr key={f.id} className="hover:bg-gray-100">
                                        <td className="p-3 border text-blue-600">{f.fileName}</td>
                                        <td className="p-3 border">{(f.fileSize / 1024 / 1024).toFixed(2)}</td>
                                        <td className="p-3 border text-green-600 underline cursor-pointer" onClick={() => handlePreview(f)}>View</td>
                                        <td className="p-3 border">
                                            <button onClick={() => handleDelete(f.id)} className="bg-red-500 hover:bg-red-600 text-white px-3 py-1 rounded">Delete</button>
                                        </td>
                                    </tr>
                                ))
                            ) : (
                                <tr>
                                    <td colSpan="4" className="text-center p-4">No files uploaded yet.</td>
                                </tr>
                            )}
                        </tbody>
                    </table>
                </div>

                {/* Preview */}
                {previewUrl && previewMime && (
                    <div className="fixed inset-0 z-50 bg-black/70 flex justify-center items-center p-4">
                        <div className="relative bg-white rounded-2xl shadow-2xl w-full max-w-4xl overflow-hidden">
                            <button
                                onClick={() => setPreviewUrl(null)}
                                className="absolute top-3 right-3 bg-red-500 hover:bg-red-600 text-white text-sm px-4 py-1.5 rounded-full shadow-md"
                            >
                                Close
                            </button>
                            <div className="p-4 flex justify-center items-center bg-gray-50">
                                {previewMime.startsWith('image/') ? (
                                    <img src={previewUrl} alt="Preview" className="h-auto w-full rounded-lg" />
                                ) : previewMime.startsWith('video/') ? (
                                    <video src={previewUrl} controls className="max-h-[75vh] rounded-lg" />
                                ) : previewMime.startsWith('audio/') ? (
                                    <audio src={previewUrl} controls className="w-full p-4 bg-white rounded-lg" />
                                ) : (
                                    <iframe src={previewUrl} title="Preview" className="w-full h-[80vh] rounded-xl" />
                                )}
                            </div>
                        </div>
                    </div>
                )}
            </main>
        </div>
    );
}
