import AuthForm from "../_components/AuthForm";

export default function Signin(){

    return (
        <div className="flex flex-col gap-4 justify-center items-center min-h-screen">
            <h1>Welcome back!</h1>
            <AuthForm 
            formName="login-form" 
            buttonName="Signin" 
            url={`${process.env.NEXT_PUBLIC_API_URL}/auth/user/api/login`}
            />
        </div>
    );
}