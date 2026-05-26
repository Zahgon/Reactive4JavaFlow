/*
 * Copyright 2017 David Karnok
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package hu.akarnokd.reactive4javaflow.disposables;

import hu.akarnokd.reactive4javaflow.functionals.AutoDisposable;
import hu.akarnokd.reactive4javaflow.impl.util.OpenHashSet;
import java.util.Objects;

public final class CompositeAutoDisposable implements AutoDisposable {

    volatile boolean closed;

    OpenHashSet<AutoDisposable> set;

    public CompositeAutoDisposable() {
    }

    public CompositeAutoDisposable(AutoDisposable... disposables) {
        int c = disposables.length;
        if (c != 0) {
            set = new OpenHashSet<>(c);
            for (AutoDisposable d : disposables) {
                set.add(d);
            }
        }
    }

    public CompositeAutoDisposable(Iterable<? extends AutoDisposable> disposables) {
        for (AutoDisposable d : disposables) {
            if (set == null) {
                set = new OpenHashSet<>();
            }
            set.add(d);
        }
    }

    @Override
    public void close() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean isClosed() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean add(AutoDisposable d) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean remove(AutoDisposable d) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public boolean delete(AutoDisposable d) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void clear() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
