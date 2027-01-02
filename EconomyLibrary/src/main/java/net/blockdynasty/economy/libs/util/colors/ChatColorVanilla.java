/**
 * Copyright 2026 Federico Barrionuevo "@federkone"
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

package net.blockdynasty.economy.libs.util.colors;

public class ChatColorVanilla implements ChatColorProvider {

    public String stringValueOf(Colors color) {
       return Color.of(color).getVanillaFormat();
    }
    @Override
    public String stringValueOf(String color) {
        return Color.of(color).getVanillaFormat();
    }

    @Override
    public String formatColorToPlaceholder(String string) {
        return Color.of(string).getVanillaFormat();
    }

    @Override
    public String formatColorToPlaceholder(Colors color) {
        return Color.of(color).getVanillaFormat();
    }



    //public static boolean isLegacyColor( String colorName ) {
    //    return !stringValueOf(colorName).equals("UNKNOWN");
    //}
}
