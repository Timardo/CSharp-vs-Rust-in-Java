package net.timardo;

import java.lang.foreign.*;
import java.lang.invoke.MethodHandle;
import java.nio.file.Path;
import java.nio.file.Paths;

public class NativeTestModern {
    public static int runTest(String dllPath, String functionName, int input) throws Throwable {
        SymbolLookup lib = SymbolLookup.libraryLookup(Paths.get(dllPath), Arena.global());
        MemorySegment symbol = lib.find(functionName).orElseThrow(() -> new RuntimeException("Function not found: " + functionName));
        FunctionDescriptor descriptor = FunctionDescriptor.of(ValueLayout.JAVA_INT, ValueLayout.JAVA_INT);
        MethodHandle method = Linker.nativeLinker().downcallHandle(symbol, descriptor);
        return (int) method.invokeExact(input);
    }
}
