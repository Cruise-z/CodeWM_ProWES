"""
Test suite for the Flappy Bird game implementation.
This module tests the deterministic, step-based API of the game mechanics
without any GUI or real-time input dependencies.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird
from flappy_bird_game.collision import bird_hits_boundary, bird_hits_pipe


def test_game_initialization():
    """Test that Game initializes with correct default values."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 2.0
    assert game.score == 0
    assert game.state == "running"
    assert game.end_when_no_pipes is True
    assert isinstance(game.bird, Bird)
    assert len(game.pipes) == 0


def test_bird_initialization():
    """Test that Bird initializes with correct default values."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test that Bird flap applies correct impulse."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Store initial velocity
    initial_velocity = bird.vy
    
    # Apply flap
    bird.flap()
    
    # Velocity should increase by flap_impulse (default -8.0)
    assert bird.vy == initial_velocity + bird.flap_impulse


def test_bird_apply_gravity():
    """Test that Bird apply_gravity increases velocity correctly."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Store initial velocity
    initial_velocity = bird.vy
    
    # Apply gravity
    bird.apply_gravity(0.5)
    
    # Velocity should increase by gravity
    assert bird.vy == initial_velocity + 0.5


def test_bird_update_position():
    """Test that Bird update_position correctly updates y position."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Set initial velocity
    bird.vy = 5.0
    
    # Store initial y position
    initial_y = bird.y
    
    # Update position
    bird.update_position()
    
    # Y position should increase by velocity
    assert bird.y == initial_y + bird.vy


def test_bird_bounds():
    """Test that Bird bounds returns correct tuple."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    left, top, right, bottom = bird.bounds()
    
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 320


def test_pipe_initialization():
    """Test that Pipe initializes with correct default values."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test that Pipe move correctly updates x position."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Store initial x position
    initial_x = pipe.x
    
    # Move pipe
    pipe.move(-2.0)
    
    # X position should decrease by dx
    assert pipe.x == initial_x - 2.0


def test_pipe_gap_bounds():
    """Test that Pipe gap_bounds returns correct tuple."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 200
    assert gap_bottom == 350


def test_pipe_body_regions():
    """Test that Pipe body_regions returns correct tuples."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(600)
    
    # Upper pipe rectangle (x, y, width, height)
    assert upper_rect == (300, 0, 50, 200)
    
    # Lower pipe rectangle (x, y, width, height)
    assert lower_rect == (300, 350, 50, 250)


def test_collision_bird_boundary():
    """Test that bird_hits_boundary detects boundary collisions correctly."""
    # Create bird at top boundary
    bird_top = Bird(x=100, y=0, width=30, height=20)
    
    # Create bird at bottom boundary
    bird_bottom = Bird(x=100, y=580, width=30, height=20)
    
    # Create bird within boundaries
    bird_middle = Bird(x=100, y=300, width=30, height=20)
    
    # Top boundary collision
    assert bird_hits_boundary(bird_top, 600) is True
    
    # Bottom boundary collision
    assert bird_hits_boundary(bird_bottom, 600) is True
    
    # Within boundaries
    assert bird_hits_boundary(bird_middle, 600) is False


def test_collision_bird_pipe_upper():
    """Test that bird_hits_pipe detects upper pipe collisions correctly."""
    # Create bird colliding with upper pipe
    bird_collide_upper = Bird(x=320, y=190, width=30, height=20)
    
    # Create bird not colliding with upper pipe
    bird_no_collide_upper = Bird(x=320, y=210, width=30, height=20)
    
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Collision with upper pipe
    assert bird_hits_pipe(bird_collide_upper, pipe, 600) is True
    
    # No collision with upper pipe
    assert bird_hits_pipe(bird_no_collide_upper, pipe, 600) is False


def test_collision_bird_pipe_lower():
    """Test that bird_hits_pipe detects lower pipe collisions correctly."""
    # Create bird colliding with lower pipe
    bird_collide_lower = Bird(x=320, y=360, width=30, height=20)
    
    # Create bird not colliding with lower pipe
    bird_no_collide_lower = Bird(x=320, y=340, width=30, height=20)
    
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Collision with lower pipe
    assert bird_hits_pipe(bird_collide_lower, pipe, 600) is True
    
    # No collision with lower pipe
    assert bird_hits_pipe(bird_no_collide_lower, pipe, 600) is False


def test_game_step_without_collision():
    """Test that Game.step() works correctly without collisions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Store initial state
    initial_score = game.score
    initial_bird_y = game.bird.y
    
    # Step game
    game.step()
    
    # Score should remain unchanged
    assert game.score == initial_score
    
    # Bird should have fallen due to gravity
    assert game.bird.y > initial_bird_y
    
    # Game should still be running
    assert game.state == "running"


def test_game_flap():
    """Test that Game.flap() correctly applies flap to bird."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Store initial velocity
    initial_velocity = game.bird.vy
    
    # Apply flap
    game.flap()
    
    # Velocity should increase by flap_impulse
    assert game.bird.vy == initial_velocity + game.bird.flap_impulse


def test_game_add_pipe():
    """Test that Game.add_pipe() correctly adds pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Store initial pipe count
    initial_count = len(game.pipes)
    
    # Add a pipe
    new_pipe = game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Pipe count should increase
    assert len(game.pipes) == initial_count + 1
    
    # Added pipe should be the same object returned
    assert game.pipes[-1] is new_pipe
    
    # Pipe should have correct properties
    assert new_pipe.x == 300
    assert new_pipe.width == 50
    assert new_pipe.gap_y == 200
    assert new_pipe.gap_size == 150


def test_game_scoring():
    """Test that Game correctly handles scoring when passing pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Set bird to pass through pipe
    game.bird.x = 340  # Position bird after pipe's trailing edge
    
    # Store initial score
    initial_score = game.score
    
    # Step game to trigger scoring check
    game.step()
    
    # Score should increase
    assert game.score == initial_score + 1
    
    # Pipe should be marked as scored
    assert game.pipes[0].scored is True


def test_game_collision_detection():
    """Test that Game correctly detects collisions and sets game over."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Position bird to collide with upper pipe
    game.bird.x = 320
    game.bird.y = 190
    
    # Step game to trigger collision check
    game.step()
    
    # Game should be over
    assert game.state == "game_over"
    
    # Bird should be marked as collided
    assert game.bird.collided is True


def test_game_reset():
    """Test that Game.reset() restores initial conditions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe and score
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    game.bird.x = 340  # Position bird after pipe's trailing edge
    game.step()  # This should score
    
    # Store initial conditions
    initial_score = game.score
    initial_bird_x = game.bird.x
    initial_bird_y = game.bird.y
    initial_bird_vy = game.bird.vy
    initial_state = game.state
    
    # Reset game
    game.reset()
    
    # Score should reset to zero
    assert game.score == 0
    
    # Bird should be reset to initial position
    assert game.bird.x == initial_bird_x
    assert game.bird.y == initial_bird_y
    assert game.bird.vy == initial_bird_vy
    
    # Game should be running again
    assert game.state == "running"
    
    # Pipes should be cleared
    assert len(game.pipes) == 0


def test_game_completion_when_no_active_pipes():
    """Test that Game sets state to 'completed' when no pipes remain."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Set end_when_no_pipes to True (default)
    game.end_when_no_pipes = True
    
    # Step game without pipes
    game.step()
    
    # Game should be completed
    assert game.state == "completed"
    
    # Set end_when_no_pipes to False
    game.end_when_no_pipes = False
    
    # Step game again
    game.step()
    
    # Game should still be running
    assert game.state == "running"