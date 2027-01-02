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

package net.blockdynasty.economy.core.domain.entities.offers;

import net.blockdynasty.economy.core.domain.entities.account.Player;
import net.blockdynasty.economy.core.domain.entities.currency.Currency;
import net.blockdynasty.economy.core.domain.entities.currency.ICurrency;

import java.math.BigDecimal;
import java.util.Objects;

public class Offer implements IOffer {
    private Player vendedor;
    private Player comprador;
    private BigDecimal cantidad;  //puede ser de tipo balance, compuesto por currency y cantidad.
    private Currency tipoCantidad;
    private BigDecimal monto;
    private Currency tipoMonto;

    public Offer(Player vendedor, Player comprador, BigDecimal cantidad, BigDecimal monto, ICurrency tipoCantidad, ICurrency tipoMonto) {
        this.vendedor = vendedor;
        this.comprador = comprador;
        this.cantidad = cantidad;
        this.tipoCantidad = Currency.builder().copy(tipoCantidad).build();;
        this.monto = monto;
        this.tipoMonto = Currency.builder().copy(tipoMonto).build();;
    }

    public Player getVendedor() {
        return this.vendedor;
    }

    public Player getComprador() {
        return this.comprador;
    }

    //cantidad de moneda ofertada
    public BigDecimal getCantidad() {
        return this.cantidad;
    }

    //tipo de moneda ofertada
    public ICurrency getTipoCantidad() {
        return this.tipoCantidad;
    }

    //monto a pagar
    public BigDecimal getMonto() {
        return this.monto;
    }
    //tipo de moneda monto a pagar
    public ICurrency getTipoMonto() {
        return this.tipoMonto;
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.vendedor.getUuid().toString(), this.comprador.getUuid().toString());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Offer offer = (Offer) o;
        return Objects.equals(vendedor.getUuid().toString(), offer.vendedor.getUuid().toString()) &&
                Objects.equals(comprador.getUuid().toString(), offer.comprador.getUuid().toString());
    }

}
