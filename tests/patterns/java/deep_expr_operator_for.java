class Foo {
    void bar() {
        //ERROR: match
        for (baz(foo(42)); ; baz(qux(1))) {
            baz();
        }
        for (baz(foo(43)); ; baz(qux(1))) {
            baz();
        }
    }
}
