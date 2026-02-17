// FFM API
#[unsafe(no_mangle)]
pub extern "C" fn testRust(a: i32) -> i32 {
    do_test(a) * 11
}

// JNI: Java_<package>_<class>_<method>
#[unsafe(no_mangle)]
pub extern "C" fn Java_net_timardo_NativeTestLegacy_testRust(_env: *mut (), _class: *mut (), a: i32) -> i32 {
    do_test(a) * 13
}

fn do_test(a: i32) -> i32 {
    a * 7
}

#[cfg(test)]
mod tests {
    use std::ptr::null_mut;
    use super::*;

    #[test]
    fn it_works() {
        let result = do_test(2);
        assert_eq!(result, 2 * 7);

        let result = testRust(2);
        assert_eq!(result, 2 * 7 * 11);
        
        let dummy: *mut () = null_mut();
        let result = Java_net_timardo_NativeTestLegacy_testRust(dummy, dummy, 2);
        assert_eq!(result, 2 * 7 * 13);
    }
}
