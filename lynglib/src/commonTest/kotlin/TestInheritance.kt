/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

import kotlinx.coroutines.test.runTest
import net.sergeych.lyng.eval
import kotlin.test.Test

/*
 * Copyright 2025 Sergey S. Chernov real.sergeych@gmail.com
 *
 * SPDX-License-Identifier: LicenseRef-NoClaude-1.0
 * See LICENSE in the project root for the full terms.
 *
 */

class TestInheritance {

    @Test
    fun testInheritanceSpecification() = runTest { 
        eval("""
        // Single inheritance specification test (MI deferred)

        class Foo() {
            var a = 1
            var tag = "F"

            fun runA() {
                "ResultA:" + a
            }

            fun common() {
                "CommonA"
            }

            private fun privateInFoo() {
            }

            protected fun protectedInFoo() {
            }
        }

        class Bar() {
            var b = 3
            var tag = "B"

            fun runB() {
                "ResultB:" + b
            }

            fun common() {
                "CommonB"
            }
        }

        class FooBar : Foo() {
            fun commonFromFoo() {
                this@Foo.common()
                (this as Foo).common()
            }

            fun tagFromFoo() { this@Foo.tag }
        }

        val fb = FooBar()

        assertEquals("ResultA:1", fb.runA())
        assertEquals("CommonA", fb.common())

        assertEquals("F", fb.tag)
        fb.tag = "X"
        assertEquals("X", fb.tag)
        assertEquals("X", (fb as Foo).tag)

        class Buzz : Bar()
        val buzz = Buzz()

        assertEquals("ResultB:3", buzz.runB())

        assertEquals("ResultB:3", (buzz as? Bar)?.runB())
        assertEquals(null, (buzz as? Foo)?.runA())
        """.trimIndent())
    }

    @Test
    fun testMITypes() = runTest {
        eval("""
            import lyng.serialization
            
            class Point()
            class Color(val r, val g, val b)
            
            class ColoredPoint(val x, val y, val r, val g, val b): Point()
            
            
            val cp = ColoredPoint(1,2,30,40,50)

            // cp is Point and ColoredPoint:
            assert(cp is ColoredPoint)
            assert(cp is Point)
            assert(!(cp is Color))
            
            // Color fields must be in ColoredPoint:
            assertEquals(30, cp.r)
            assertEquals(40, cp.g)
            assertEquals(50, cp.b)

            // point fields must be available too:
            assertEquals(1, cp.x)
            assertEquals(2, cp.y)


            // cast to unrelated type should be null:
            val color = cp as? Color
            assertEquals(null, color)
            
            // converted to Point, cp fields are still available:
            val p = cp as Point
            assert(p is Point)
        """)
    }

}
