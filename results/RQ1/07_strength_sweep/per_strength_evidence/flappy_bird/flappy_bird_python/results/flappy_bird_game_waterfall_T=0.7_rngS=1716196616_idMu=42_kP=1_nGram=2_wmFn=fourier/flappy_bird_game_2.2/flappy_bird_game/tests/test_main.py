"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


def test_initialization():
    """Test that the game initializes correctly."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 2.0
    assert game.bird is not None
    assert isinstance(game.bird, Bird)
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is True


def test_bird_physics():
    """Test bird physics including gravity and flapping."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Check initial bird state
    bird = game.bird
    assert bird.x == 50
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.alive is True
    assert bird.collided is False
    
    # Apply gravity and update position
    game.step()
    assert bird.vy == 0.5  # Gravity applied
    assert bird.y == 300.5  # Position updated
    
    # Flap and check effect
    game.flap()
    assert bird.vy == -8.0  # Flap impulse
    assert bird.y == 300.5  # Position before next update
    
    # Update again
    game.step()
    assert bird.y == 292.5  # Position after flap and gravity


def test_pipe_movement():
    """Test pipe horizontal movement and lifecycle."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Check pipe properties
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False
    
    # Move pipe and check
    game.step()
    assert pipe.x == 298  # Moved left by pipe_speed
    
    # Move pipe off screen
    for _ in range(200):  # Move enough to go off-screen
        game.step()
    
    # Pipe should be inactive now
    assert pipe.active is False


def test_collision_detection():
    """Test collision detection with boundaries and pipes."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe that will cause collision
    game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    
    # Make bird collide with bottom boundary
    game.bird.y = 600  # Set bird at bottom boundary
    game.bird.vy = 0
    game.step()
    
    assert game.state == 'game_over'
    assert game.bird.collided is True
    
    # Reset game
    game.reset()
    
    # Make bird collide with pipe
    game.bird.y = 250  # Set bird to pass through pipe gap
    game.bird.x = 120  # Set bird position near pipe
    game.bird.vy = 0
    
    # Move pipe into collision position
    game.pipes[0].x = 50
    game.step()
    
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_scoring_mechanics():
    """Test scoring when bird passes through pipes."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe
    pipe = game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    
    # Position bird to pass through pipe
    game.bird.x = 120
    game.bird.y = 250
    game.bird.vy = 0
    
    # Move pipe past bird position
    game.pipes[0].x = 50
    game.step()
    
    # Bird should be scored
    assert game.score == 1
    assert pipe.scored is True
    
    # Move pipe further
    game.pipes[0].x = 0
    game.step()
    
    # Score should not change
    assert game.score == 1


def test_game_reset():
    """Test that game resets properly to initial conditions."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe and score
    game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    game.bird.x = 120
    game.bird.y = 250
    game.bird.vy = 0
    game.pipes[0].x = 50
    game.step()  # Trigger scoring
    
    # Verify game state
    assert game.score == 1
    assert game.state == 'running'
    
    # Reset game
    game.reset()
    
    # Check that game returns to initial state
    assert game.bird.x == 50
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'


def test_completion_condition():
    """Test that game completes when no pipes remain and end_when_no_pipes is True."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe and move it off-screen
    pipe = game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    for _ in range(200):  # Move pipe off-screen
        game.step()
    
    # Game should complete since no active pipes remain
    assert game.state == 'completed'


def test_multiple_pipes():
    """Test game with multiple pipes and their interactions."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add multiple pipes
    game.add_pipe(x=150, width=50, gap_y=200, gap_size=150)
    game.add_pipe(x=300, width=50, gap_y=300, gap_size=150)
    game.add_pipe(x=450, width=50, gap_y=250, gap_size=150)
    
    # Check pipe count
    assert len(game.pipes) == 3
    
    # Move all pipes off-screen
    for _ in range(200):
        game.step()
    
    # All pipes should be inactive
    for pipe in game.pipes:
        assert pipe.active is False
    
    # Game should complete
    assert game.state == 'completed'


def test_deterministic_behavior():
    """Test that game behaves deterministically across runs."""
    # Create two identical games
    game1 = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    game2 = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add same pipes to both games
    game1.add_pipe(x=200, width=50, gap_y=200, gap_size=150)
    game2.add_pipe(x=200, width=50, gap_y=200, gap_size=150)
    
    # Run same sequence of actions
    for i in range(10):
        if i % 2 == 0:
            game1.flap()
            game2.flap()
        
        game1.step()
        game2.step()
        
        # Compare states
        state1 = game1.get_state()
        state2 = game2.get_state()
        
        assert state1['score'] == state2['score']
        assert state1['bird']['x'] == state2['bird']['x']
        assert state1['bird']['y'] == state2['bird']['y']
        assert state1['bird']['vy'] == state2['bird']['vy']
        assert state1['state'] == state2['state']