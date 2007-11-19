
/*
 * @(#)TrustedIssuerAttribute.java
 *
 * Copyright 2005-2006 Swedish Institute of Computer Science All Rights Reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 *
 *   1. Redistribution of source code must retain the above copyright notice,
 *      this list of conditions and the following disclaimer.
 * 
 *   2. Redistribution in binary form must reproduce the above copyright
 *      notice, this list of conditions and the following disclaimer in the
 *      documentation and/or other materials provided with the distribution.
 *
 * Neither the name of Swedish Institute of Computer Science or the names of 
 * contributors may be used to endorse or promote products derived from this 
 * software without specific prior written permission.
 * 
 * This software is provided "AS IS," without a warranty of any kind. ALL
 * EXPRESS OR IMPLIED CONDITIONS, REPRESENTATIONS AND WARRANTIES, INCLUDING
 * ANY IMPLIED WARRANTY OF MERCHANTABILITY, FITNESS FOR A PARTICULAR PURPOSE
 * OR NON-INFRINGEMENT, ARE HEREBY EXCLUDED. THE SWEDISH INSTITUE OF COMPUTER 
 * SCIENCE ("SICS") AND ITS LICENSORS SHALL NOT BE LIABLE FOR ANY DAMAGES 
 * SUFFERED BY LICENSEE AS A RESULT OF USING, MODIFYING OR DISTRIBUTING THIS 
 * SOFTWARE OR ITS DERIVATIVES. IN NO EVENT WILL SICS OR ITS LICENSORS BE 
 * LIABLE FOR ANY LOST REVENUE, PROFIT OR DATA, OR FOR DIRECT, INDIRECT, 
 * SPECIAL, CONSEQUENTIAL, INCIDENTAL OR PUNITIVE DAMAGES, HOWEVER CAUSED
 * AND REGARDLESS OF THE THEORY OF LIABILITY, ARISING OUT OF THE USE OF OR
 * INABILITY TO USE THIS SOFTWARE, EVEN IF SICS HAS BEEN ADVISED OF THE
 * POSSIBILITY OF SUCH DAMAGES.
 *
 * You acknowledge that this software is not designed or intended for use in
 * the design, construction, operation or maintenance of any nuclear facility.
 */

package com.sun.xacml.attr;

import java.net.URI;

import com.sun.xacml.ctx.Attribute;

/**
 * Convenience class that represents the trusted issuer attribute.
 * 
 * @author Ludwig Seitz
 *
 */
public class TrustedIssuerAttribute extends Attribute {
   
    /**
     * The static id URI of the trusted issuer
     */
    private static URI idURI;
    
    /**
     * The static value URI of the trusted issuer
     */
    private static URI valueURI;
    
    /**
     * The static attributeValue of the trusted issuer
     */
    private static AttributeValue value;
    
    /**
     * RuntimeException that wraps an Exception thrown during the
     * creation of idURI, null if none.
     */
    private static RuntimeException earlyException;
    
    /**
     * Static initializer that initializes the identifierURI
     * class field so that we can catch any exceptions thrown
     * by URI(String) and transform them into a RuntimeException.
     * Such exceptions should never happen but should be reported
     * properly if they ever do.
     */
    static {
        try {
            idURI = URI.create("urn:oasis:names:tc:xacml:3.0:issuer:"
                    + "issuer-id");
        } catch (IllegalArgumentException e) {
            earlyException = e;
        }
    }
    
    
    /**
     * Static initializer that initializes the value AttributeValue
     * class field so that we can catch any exceptions thrown
     * by URI(String) and transform them into a RuntimeException.
     * Such exceptions should never happen but should be reported
     * properly if they ever do.
     */
    static {
        try {
            valueURI = URI.create("urn:oasis:names:tc:xacml:3.0:issuer:"
                    + "trusted");
        } catch (IllegalArgumentException e) {
            earlyException = e;
        }
        value = new AnyURIAttribute(valueURI);
    }
    
    /**
     * Constructor that creates a TrustedIssuerAttribute
     *
     */
    public TrustedIssuerAttribute() {
        super(TrustedIssuerAttribute.idURI, null, 
                TrustedIssuerAttribute.value);
        if (earlyException != null) {
            throw earlyException;
        }
    }
    
    /**
     * Override the normal constructors of <code>Attribute</code>,
     * and throw an exception
     * 
     * @param id  Unused
     * @param issuer  Unused
     * @param value  Unused
     * 
     * @throws RuntimeException 
     */
    public TrustedIssuerAttribute(URI id, String issuer,
                AttributeValue value) throws RuntimeException {
        super(id, issuer, value);
        throw new RuntimeException("Using parametrized constructor for"
               + "TrustedIssuerAttribute objects is not allowed");
        
    }
   
    /**
     * Override the normal constructors of <code>Attribute</code>,
     * and throw an exception
     * 
     * @param id  Unused
     * @param type  Unused
     * @param issuer  Unused
     * @param value  Unused
     */
    public TrustedIssuerAttribute(URI id, URI type, String issuer,
            AttributeValue value) {
        super(id, issuer, value);
        throw new RuntimeException("Using parametrized constructor for"
                + "TrustedIssuerAttribute objects is not allowed");
    }
    
    
    /**
     * Override the normal equals() method, so that two 
     * TrustedIssuerAttributes are always considered equal.
     * @param attr  The attribute to be compared against.
     * @return true if both are instances of 
     *          <code>TrustedIssuerAttribute</code> or if
     *          the superclass method equals returns true,
     *          false otherwise.
     */    
    public boolean equals(Attribute attr) {
        if (attr instanceof TrustedIssuerAttribute) {
            return true;
        }
        if (!idURI.equals(attr.getId())) {
            return false;
        }
        return value.equals(attr.getValue());
    }
}
