"""
A minimal headless demonstration of the Flappy Bird game.
This file serves as the runtime entrypoint and shows basic game flow.
"""

from flappy_bird_game import Game


def main():
    """Run a simple deterministic game simulation."""
    # Initialize game with standard parameters
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add some pipes deterministically
    game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    game.add_pipe(x=350, width=50, gap_y=300, gap_size=150)
    
    print("Starting Flappy Bird simulation...")
    print(f"Initial state: {game.get_state()}")
    
    # Run a few steps to show the game dynamics
    for step in range(10):
        print(f"\nStep {step + 1}:")
        game.step()
        state = game.get_state()
        print(f"  Bird position: ({game.bird.x:.1f}, {game.bird.y:.1f})")
        print(f"  Bird velocity: {game.bird.vy:.1f}")
        print(f"  Game state: {state['state']}")
        print(f"  Score: {state['score']}")
        
        # Check if game is over
        if state['state'] == 'game_over':
            print("  Bird crashed! Game Over.")
            break
    
    # Reset and run another sequence
    print("\nResetting game...")
    game.reset()
    print(f"After reset: {game.get_state()}")
    
    # Flap once and step
    game.flap()
    game.step()
    state = game.get_state()
    print(f"After flap and step: {state}")


if __name__ == "__main__":
    main()