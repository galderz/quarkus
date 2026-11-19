package io.quarkus.runtime.graal;

import java.net.InetAddress;

import org.wildfly.common.net.CidrAddress;

import com.oracle.svm.core.annotate.Alias;
import com.oracle.svm.core.annotate.InjectAccessors;
import com.oracle.svm.core.annotate.TargetClass;

/*
 * The following substitutions are required because of a new restriction in GraalVM 19.3.0 that prohibits the presence of
 * java.net.Inet4Address and java.net.Inet6Address in the image heap. Each field annotated with @InjectAccessors is lazily
 * recomputed at runtime on first access while CidrAddress.class can still be initialized during the native image build.
 */
@TargetClass(CidrAddress.class)
final class Target_org_wildfly_common_net_CidrAddress {

    @Alias
    public static Target_org_wildfly_common_net_CidrAddress create(InetAddress networkAddress, int netmaskBits) {
        return null;
    }

    @Alias
    @InjectAccessors(WildflyCidrAddress4Accessor.class)
    public static CidrAddress INET4_ANY_CIDR;

    @Alias
    @InjectAccessors(WildflyCidrAddress6Accessor.class)
    public static CidrAddress INET6_ANY_CIDR;

    static class CidrAddressUtil {
        static Target_org_wildfly_common_net_CidrAddress newInstance(InetAddress networkAddress, int netmaskBits) {
            return Target_org_wildfly_common_net_CidrAddress.create(networkAddress, netmaskBits);
        }
    }
}

class WildflyCidrAddress4Accessor {

    private static volatile Target_org_wildfly_common_net_CidrAddress INET4_ANY_CIDR;

    static Target_org_wildfly_common_net_CidrAddress get() {
        Target_org_wildfly_common_net_CidrAddress result = INET4_ANY_CIDR;
        if (result == null) {
            result = initializeOnce();
        }
        return result;
    }

    static void set(Target_org_wildfly_common_net_CidrAddress value) {
        // no-op: value is recomputed at runtime via get()
    }

    private static synchronized Target_org_wildfly_common_net_CidrAddress initializeOnce() {
        Target_org_wildfly_common_net_CidrAddress result = INET4_ANY_CIDR;
        if (result != null) {
            return result;
        }
        result = Target_org_wildfly_common_net_CidrAddress.CidrAddressUtil.newInstance(
                org.wildfly.common.net.Inet.INET4_ANY, 0);
        INET4_ANY_CIDR = result;
        return result;
    }
}

class WildflyCidrAddress6Accessor {

    private static volatile Target_org_wildfly_common_net_CidrAddress INET6_ANY_CIDR;

    static Target_org_wildfly_common_net_CidrAddress get() {
        Target_org_wildfly_common_net_CidrAddress result = INET6_ANY_CIDR;
        if (result == null) {
            result = initializeOnce();
        }
        return result;
    }

    static void set(Target_org_wildfly_common_net_CidrAddress value) {
        // no-op: value is recomputed at runtime via get()
    }

    private static synchronized Target_org_wildfly_common_net_CidrAddress initializeOnce() {
        Target_org_wildfly_common_net_CidrAddress result = INET6_ANY_CIDR;
        if (result != null) {
            return result;
        }
        result = Target_org_wildfly_common_net_CidrAddress.CidrAddressUtil.newInstance(
                org.wildfly.common.net.Inet.INET6_ANY, 0);
        INET6_ANY_CIDR = result;
        return result;
    }
}
