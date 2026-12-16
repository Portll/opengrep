class Foo {
    void bar() {
        //ERROR: match
        if (foo(42) > 0) {
            baz();
        }
        if (foo(43) > 0) {
            baz();
        }
    }
}
