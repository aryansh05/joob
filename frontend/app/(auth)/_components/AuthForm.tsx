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
            {message && <p role="status">{message}</p>}
            {error && <p role="alert">{error}</p>}
            <label>
                <p>Email:</p>
                <input name="email" placeholder="you@example.com" required type="email" value={email} onChange={x => setEmail(x.target.value)}/>
            </label>
            <label>
                <p>Password:</p>
                <div className="flex gap-2">
                    <input name="password" placeholder="**********" required type={isVisible ? "text" : "password"} value={password} onChange={x => setPassword(x.target.value)}/>
                    <button className="text-gray-500" type="button" onClick={() => setIsVisible(!isVisible)}>
                        {isVisible ? <EyeDashed /> : <EyeClosed />}
                    </button>
                </div>
            </label>
            <button disabled={isSubmit} >{isSubmit ? buttonName + "..." : buttonName}</button>
        </form>
    );
}