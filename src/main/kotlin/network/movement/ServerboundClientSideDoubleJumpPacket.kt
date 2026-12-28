package fr.herobrine.network.movement

import fr.herobrine.network.AbstractPacket
import fr.herobrine.network.PacketInfo
import fr.herobrine.util.identifier
import net.minecraft.network.codec.ByteBufCodecs
import net.minecraft.network.codec.StreamCodec

/**
 * Packet envoyé au serveur afin d'activer ou non le double saut côté client. Envoyé à la connexion,
 * si le serveur écoute ce channel, puis à chaque changement de l'option. Tant qu'il n'a rien reçu,
 * le serveur gère lui-même le double saut.
 *
 * @property enabled `true` si le client gère lui-même le double saut, `false` s'il le laisse au serveur
 */
data class ServerboundClientSideDoubleJumpPacket(
    val enabled: Boolean
): AbstractPacket() {
    override fun packetInfo() = PACKET_INFO

    companion object {
        @JvmField
        val PACKET_INFO = PacketInfo(
            identifier = identifier("herobrine:movement/client_side_double_jump"),
            streamCodec = StreamCodec.composite(
                ByteBufCodecs.BOOL, ServerboundClientSideDoubleJumpPacket::enabled,
                ::ServerboundClientSideDoubleJumpPacket
            )
        )
    }
}
