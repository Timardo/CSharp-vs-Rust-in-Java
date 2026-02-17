using System.Runtime.InteropServices;

namespace CSharp
{
    public class Lib
    {
        // FFM API
        [UnmanagedCallersOnly(EntryPoint = "testCsharp")]
        public static int Test(int a) => DoTest(a) * 3;

        // JNI (Java 8)
        [UnmanagedCallersOnly(EntryPoint = "Java_net_timardo_NativeTestLegacy_testCsharp")]
        public static int Test(IntPtr env, IntPtr clazz, int a) => DoTest(a) * 5;

        private static int DoTest(int a) => a * 2;
    }
}
