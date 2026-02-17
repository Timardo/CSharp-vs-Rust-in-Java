package net.timardo;

public class Main {
    public static void main(String[] args) throws Throwable {
        System.out.println("Starting Test...");
        
        System.out.println("--- Testing Rust ---");
        NativeTestLegacy legacy = new NativeTestLegacy();
        System.loadLibrary("rust");
        System.out.println("Legacy Result: " + legacy.testRust(10));
        
        NativeTestModern modern = new NativeTestModern();
        String rustDll = System.getProperty("user.dir") + "/../rust/target/release/rust.dll";
        System.out.println("Modern Result: " + modern.runTest(rustDll, "testRust", 10));

        System.out.println("--- Testing C# ---");
        System.loadLibrary("CSharp");
        System.out.println("Legacy Result: " + legacy.testCsharp(10));
        
        String cSharpDll = System.getProperty("user.dir") + "/../csharp/bin/Release/net8.0/win-x64/publish/CSharp.dll";
        System.out.println("Modern Result: " + modern.runTest(cSharpDll, "testCsharp", 10));
    }
}
