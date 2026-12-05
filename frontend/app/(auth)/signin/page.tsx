import AuthForm from "../_components/AuthForm";

export default function Signin(){

    return (
        <div className="grid min-h-screen place-items-center">
            <div className="flex flex-col gap-4 items-center max-w-fit border  border-gray-200 shadow-2xl rounded-2xl p-8">
                <h1 className="text-xl font-extralight text-amber-600 tracking-tight font-mono">Welcome back!</h1>
                <AuthForm 
                formName="login-form" 
                buttonName="Signin" 
                url={`${process.env.NEXT_PUBLIC_API_URL}/auth/user/api/login`}
                />
            </div>
        </div>
    );
}