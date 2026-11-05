"""
Test suite for the Flappy Bird game implementation.
This module tests the deterministic, step-based API of the game.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


def test_initialization():
    """Test that the game initializes correctly with default parameters."""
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
    assert game.state == "running"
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
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False
    
    # Apply gravity
    game.step()
    assert bird.vy == 0.5  # gravity should increase velocity
    assert bird.y == 300.5  # new position should reflect velocity
    
    # Flap
    game.flap()
    assert bird.vy == -8.0  # flap should give upward impulse
    assert bird.y == 300.5  # position doesn't change immediately
    
    # Step after flap
    game.step()
    assert bird.y == 292.5  # should now move upward


def test_pipe_placement_and_movement():
    """Test pipe creation and horizontal movement."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    assert isinstance(pipe, Pipe)
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False
    
    # Check pipe regions
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 200
    assert gap_bottom == 350
    
    # Check body regions
    upper_rect, lower_rect = pipe.body_regions(600)
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0   # top
    assert upper_rect[2] == 350  # right
    assert upper_rect[3] == 200  # bottom (gap top)
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == 350  # top (gap bottom)
    assert lower_rect[2] == 350  # right
    assert lower_rect[3] == 600  # bottom
    
    # Move the pipe
    game.step()
    assert pipe.x == 298  # moved left by pipe_speed


def test_collision_detection():
    """Test boundary and pipe collision detection."""
    from flappy_bird_game.collision import bird_hits_boundary, bird_hits_pipe
    
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Test boundary collision - bird hitting bottom
    bird = game.bird
    bird.y = 600  # Just at the bottom edge
    assert bird_hits_boundary(bird, 600) is True
    
    # Test boundary collision - bird hitting top
    bird.y = -10  # Above top
    assert bird_hits_boundary(bird, 600) is True
    
    # Reset bird position
    bird.y = 300
    
    # Create a pipe and check for collision
    pipe = game.add_pipe(x=150, width=50, gap_y=200, gap_size=150)
    
    # Bird hits top of pipe (upper region)
    bird.y = 190
    bird.x = 175
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird hits bottom of pipe (lower region)
    bird.y = 370
    bird.x = 175
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird passes through gap (no collision)
    bird.y = 275
    bird.x = 175
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_scoring_mechanics():
    """Test that scoring works correctly when passing pipes."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe
    pipe = game.add_pipe(x=150, width=50, gap_y=200, gap_size=150)
    
    # Make sure it's active
    assert pipe.active is True
    assert pipe.scored is False
    
    # Position bird to pass through pipe (before it)
    game.bird.x = 140
    game.bird.y = 275
    game.step()  # Bird moves to right
    assert pipe.scored is False
    
    # Now move bird past the pipe (after it)
    game.bird.x = 200
    game.step()  # Bird moves to right
    assert pipe.scored is True
    assert game.score == 1


def test_game_over_logic():
    """Test that game ends correctly upon collision."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe and position bird to collide
    pipe = game.add_pipe(x=150, width=50, gap_y=200, gap_size=150)
    game.bird.x = 175
    game.bird.y = 200  # Collides with top of pipe
    
    # Check preconditions
    assert game.state == "running"
    assert game.bird.alive is True
    assert game.bird.collided is False
    
    # Step to trigger collision
    game.step()
    
    # Check postconditions
    assert game.state == "game_over"
    assert game.bird.collided is True
    assert game.bird.alive is False


def test_reset_functionality():
    """Test that game resets properly to initial conditions."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Modify game state
    game.bird.y = 500
    game.bird.vy = 10
    game.bird.alive = False
    game.bird.collided = True
    game.add_pipe(x=150, width=50, gap_y=200, gap_size=150)
    game.score = 10
    game.state = "game_over"
    
    # Reset game
    game.reset()
    
    # Check that everything is back to initial values
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0.0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.pipes == []
    assert game.score == 0
    assert game.state == "running"


def test_completion_when_no_active_pipes():
    """Test that game completes when no active pipes remain."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Set end_when_no_pipes to True
    game.end_when_no_pipes = True
    
    # Add a pipe and move it off-screen to make it inactive
    pipe = game.add_pipe(x=-100, width=50, gap_y=200, gap_size=150)
    # Move it beyond left edge
    for _ in range(100):  # enough steps to move it completely off-screen
        game.step()
    
    # Check that it is inactive
    assert pipe.active is False
    
    # Check that game state has changed to completed
    assert game.state == "completed"