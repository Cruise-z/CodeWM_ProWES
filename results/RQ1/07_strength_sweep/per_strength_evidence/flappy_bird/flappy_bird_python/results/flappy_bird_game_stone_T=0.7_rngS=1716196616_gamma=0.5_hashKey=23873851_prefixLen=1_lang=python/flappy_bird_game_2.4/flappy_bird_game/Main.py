"""
Minimal headless demonstration of the Flappy Bird game.
This file serves as the runtime entrypoint and shows deterministic behavior
without any GUI or real-time input.
"""

from flappy_bird_game import Game


def main():
    """Run a simple deterministic demo of the Flappy Bird game."""
    # Initialize game with standard dimensions and physics
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add some pipes at deterministic positions
    game.add_pipe(x=200, width=60, gap_y=250, gap_size=150)
    game.add_pipe(x=400, width=60, gap_y=300, gap_size=150)
    game.add_pipe(x=600, width=60, gap_y=200, gap_size=150)
    
    print("Starting Flappy Bird simulation...")
    print(f"Initial state: {game.get_state()}")
    
    # Run a few steps to demonstrate gameplay
    for step in range(10):
        print(f"\nStep {step + 1}:")
        
        # Occasionally flap to show bird movement
        if step % 3 == 0:
            game.flap()
            print("  Bird flapped!")
        
        # Step the game forward
        game.step()
        state = game.get_state()
        print(f"  Bird position: ({game.bird.x:.1f}, {game.bird.y:.1f})")
        print(f"  Bird velocity: {game.bird.vy:.1f}")
        print(f"  Score: {state['score']}")
        print(f"  Game state: {state['state']}")
        
        # Stop if game is over
        if state['state'] == 'game_over':
            print("  Game Over!")
            break
    
    print("\nFinal game state:")
    final_state = game.get_state()
    print(f"  Score: {final_state['score']}")
    print(f"  Game state: {final_state['state']}")
    
    # Reset and run another sequence
    print("\nResetting game...")
    game.reset()
    print(f"After reset: {game.get_state()}")
    
    # Demonstrate pipe movement
    print("\nMoving pipes for 5 steps...")
    for step in range(5):
        game.step()
        print(f"  Pipe positions: {[p.x for p in game.pipes]}")
    
    print("\nDemo complete!")


if __name__ == "__main__":
    main()