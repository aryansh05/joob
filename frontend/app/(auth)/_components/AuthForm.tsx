"use client";

import { EyeClosed, EyeDashed } from "lucide-react";
import { useState } from "react";

type AuthFormProps = {
    formName: string;
    buttonName: string;
    url: string;
}

export default function AuthForm({formName, buttonName, url}: AuthFormProps){
    const [email, setEmail] = useState("");
    const [password, setPassword] = useState("");
    const [message, setMessage] = useState("");
    const [error, setError] = useState("");
    const [isSubmit, setIsSubmit] = useState(false);
    const [isVisible, setIsVisible] = useState(false);

    const submitData = async (event : React.SubmitEvent<HTMLFormElement>) => {
        event.preventDefault();
        setMessage("");
        setError("");
        setIsSubmit(true);

        try{
            let response = await fetch(url, {
                method: 'POST',
                body: JSON.stringify({
                    email: email,
                    password: password
                }),
                headers: {
                    "Content-type": "application/json"
                }
            });

            const text = await response.text();

            if(!response.ok){
                setError(text);
                return;
            }
            setMessage(text);
            setEmail("");
            setPassword("");
        }catch(e){
            setError(e instanceof Error ? e.message : "Something went wrong. Please try again!");
        }finally{
            setIsSubmit(false);
        }
    }
    return (
        <form className="flex flex-col gap-4" method="POST" onSubmit={submitData} id={formName}>
            {(message || error) && (
            <div className="max-w-50 text-xs tracking-tighter font-mono">
                {message && <p role="status" className="animate-notice-in text-green-600">{message}</p>}
                {error && <p role="alert" className="animate-notice-in text-red-600">{error}</p>}
            </div>
            )}
            <label className="text-sm">
                <p className="text-slate-600">Email:</p>
                <input className="mt-1 border border-gray-200 rounded-xl hover: outline-blue-600 hover:outline-1 py-1 px-2 min-w-60" name="email" placeholder="you@example.com" required type="email" value={email} onChange={x => setEmail(x.target.value)}/>
            </label>
            <label className="text-sm">
                <p className="text-slate-600">Password:</p>
                <div className="flex gap-2">
                    <input className="mt-1 border border-gray-200 rounded-xl hover: outline-blue-600 hover:outline-1 py-1 px-2 min-w-60" name="password" placeholder="**********" required type={isVisible ? "text" : "password"} value={password} onChange={x => setPassword(x.target.value)}/>
                    <button className="text-gray-500" type="button" onClick={() => setIsVisible(!isVisible)}>
                        {isVisible ? <EyeDashed size="20px"/> : <EyeClosed size="20px"/>}
                    </button>
                </div>
            </label>
            <hr className="border-t-2 border-dotted border-slate-300 my-4" />
            <button className="rounded-xl py-1 text-white shadow-md transition duration-200 hover:-translate-y-1 bg-amber-600  hover:bg-amber-700 hover:shadow-lg" disabled={isSubmit} >{isSubmit ? buttonName + "..." : buttonName}</button>
        </form>
    );
}