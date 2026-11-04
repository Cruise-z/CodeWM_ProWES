"""
Minimal headless demonstration of the Flappy Bird game.
This file provides a simple runtime entrypoint that creates a game,
adds pipes, and runs a few steps to show deterministic behavior.
"""

from flappy_bird_game import Game

def main():
    """Run a minimal demonstration of the Flappy Bird game."""
    # Create game with standard parameters
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add some pipes deterministically
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    game.add_pipe(x=500, width=60, gap_y=300, gap_size=150)
    
    print("Starting Flappy Bird simulation...")
    print(f"Initial state: {game.get_state()}")
    
    # Run a few steps
    for step_num in range(10):
        game.step()
        state = game.get_state()
        print(f"Step {step_num + 1}: score={state['score']}, "
              f"bird_y={state['bird']['y']:.1f}, "
              f"game_state={state['game_state']}")
        
        if state['game_state'] == 'game_over':
            print("Game Over!")
            break
    
    # Reset and run again
    print("\nResetting game...")
    game.reset()
    print(f"After reset: {game.get_state()}")
    
    # Take a flap
    game.flap()
    game.step()
    state = game.get_state()
    print(f"After flap and step: bird_y={state['bird']['y']:.1f}")

if __name__ == "__main__":
    main()