import AuthForm from "../_components/AuthForm";

export default function Signup(){
    return (
        <div className="flex flex-col gap-4 justify-center items-center min-h-screen">
            <h1>Join now!</h1>
            <AuthForm 
            formName="register-form" 
            buttonName="Signup" 
            url={`${process.env.NEXT_PUBLIC_API_URL}/auth/user/api/register`}
            />
        </div>
    );
}