"""
Minimal headless demonstration of the Flappy Bird game.
This file provides a simple runtime entrypoint that creates a game,
configures pipes deterministically, and steps through the game logic
without any GUI or real-time input.
"""

from flappy_bird_game import Game

def main():
    """Run a minimal deterministic demo of the Flappy Bird game."""
    # Create game with standard parameters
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
    
    # Run a few steps to show the game progression
    for step in range(20):
        print(f"\nStep {step + 1}:")
        game.step()
        state = game.get_state()
        print(f"  Bird position: ({game.bird.x:.1f}, {game.bird.y:.1f})")
        print(f"  Bird velocity: {game.bird.vy:.1f}")
        print(f"  Score: {state['score']}")
        print(f"  Game state: {state['state']}")
        
        if state['state'] == 'game_over':
            print("  *** GAME OVER ***")
            break
            
    # Reset and run another sequence
    print("\nResetting game...")
    game.reset()
    print(f"After reset: {game.get_state()}")
    
    # Step through a few more frames
    for step in range(10):
        game.step()
        state = game.get_state()
        print(f"Step {step + 1} after reset:")
        print(f"  Bird position: ({game.bird.x:.1f}, {game.bird.y:.1f})")
        print(f"  Score: {state['score']}")
        print(f"  Game state: {state['state']}")

if __name__ == "__main__":
    main()