"""
Test suite for the Flappy Bird game implementation.
This module contains pytest tests that validate the deterministic behavior
of the game components including Bird physics, Pipe movement, collision detection,
and Game orchestration.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird
from flappy_bird_game.collision import (
    bird_hits_boundary,
    bird_hits_pipe,
    rects_intersect
)


def test_bird_initialization():
    """Test Bird initialization with default values."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    assert bird.x == 100.0
    assert bird.y == 300.0
    assert bird.vy == 0.0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    # Initial state
    assert bird.vy == 0.0
    assert bird.alive is True
    
    # Apply flap
    bird.flap()
    
    # After flap, velocity should be negative (upward)
    assert bird.vy < 0.0
    assert bird.alive is True


def test_bird_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    # Apply gravity
    gravity = 0.5
    bird.apply_gravity(gravity)
    
    # Velocity should increase (downward)
    assert bird.vy == gravity


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    # Set velocity
    bird.vy = 5.0
    
    # Update position
    bird.update_position()
    
    # Position should change according to velocity
    assert bird.y == 305.0


def test_bird_boundaries():
    """Test Bird boundary collision detection."""
    # Test top boundary
    bird = Bird(x=100.0, y=0.0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Test bottom boundary
    bird = Bird(x=100.0, y=600.0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Test within boundaries
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is False


def test_pipe_initialization():
    """Test Pipe initialization."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    assert pipe.x == 300.0
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_movement():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    # Move pipe left by 3 units
    dx = -3.0
    pipe.move(dx)
    
    assert pipe.x == 297.0


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 250 - 150 / 2  # 175
    assert gap_bottom == 250 + 150 / 2  # 325


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(600)
    
    # Upper pipe region (from top to gap_top)
    expected_upper = (300, 0, 360, 175)
    assert upper_rect == expected_upper
    
    # Lower pipe region (from gap_bottom to bottom)
    expected_lower = (300, 325, 360, 600)
    assert lower_rect == expected_lower


def test_rects_intersect():
    """Test rectangle intersection logic."""
    # Non-intersecting rectangles
    rect1 = (0, 0, 50, 50)
    rect2 = (60, 60, 100, 100)
    assert rects_intersect(rect1, rect2) is False
    
    # Intersecting rectangles
    rect1 = (0, 0, 50, 50)
    rect2 = (40, 40, 100, 100)
    assert rects_intersect(rect1, rect2) is True
    
    # Identical rectangles
    rect1 = (0, 0, 50, 50)
    rect2 = (0, 0, 50, 50)
    assert rects_intersect(rect1, rect2) is True


def test_bird_pipe_collision():
    """Test Bird-Pipe collision detection."""
    bird = Bird(x=320.0, y=300.0, width=30, height=20)
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    # Bird should hit pipe (in gap area)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Test bird above gap (should not collide)
    bird = Bird(x=320.0, y=150.0, width=30, height=20)
    assert bird_hits_pipe(bird, pipe, 600) is False
    
    # Test bird below gap (should not collide)
    bird = Bird(x=320.0, y=350.0, width=30, height=20)
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_initialization():
    """Test Game initialization with default values."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 3.0
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.end_when_no_pipes is False


def test_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_without_pipes():
    """Test stepping through game without pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial state
    assert game.state == 'running'
    assert game.score == 0
    assert game.bird.alive is True
    
    # Step the game
    game.step()
    
    # State should remain running
    assert game.state == 'running'
    assert game.score == 0
    assert game.bird.alive is True


def test_game_step_with_flap():
    """Test stepping through game with bird flap."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Initial state
    assert game.bird.vy == 0.0
    initial_y = game.bird.y
    
    # Flap the bird
    game.flap()
    
    # After flap, velocity should be negative
    assert game.bird.vy < 0.0
    
    # Step the game
    game.step()
    
    # Position should have changed
    assert game.bird.y != initial_y


def test_scoring():
    """Test scoring when bird passes a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Position bird to pass the pipe
    game.bird.x = 360  # Beyond pipe edge
    game.bird.y = 300  # Within pipe gap
    
    # Step to trigger scoring
    game.step()
    
    # Score should be 1
    assert game.score == 1
    assert pipe.scored is True


def test_collision_detection():
    """Test collision detection with pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Position bird to hit pipe
    game.bird.x = 320
    game.bird.y = 300
    
    # Step to trigger collision
    game.step()
    
    # Game should be over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_boundary_collision():
    """Test collision detection with world boundaries."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Position bird at top boundary
    game.bird.y = 0
    game.bird.vy = -5.0  # Moving up
    
    # Step to trigger collision
    game.step()
    
    # Game should be over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_reset():
    """Test resetting the game to initial state."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and score
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    game.bird.x = 360
    game.bird.y = 300
    game.step()  # Trigger scoring
    
    # Verify state before reset
    assert game.score == 1
    assert len(game.pipes) == 1
    assert game.state == 'game_over'
    
    # Reset game
    game.reset()
    
    # Verify state after reset
    assert game.score == 0
    assert len(game.pipes) == 0
    assert game.state == 'running'
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.bird.x == 100.0  # Default bird position
    assert game.bird.y == 300.0  # Default bird position


def test_end_when_no_pipes():
    """Test game completion when no active pipes and end_when_no_pipes is True."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    game.end_when_no_pipes = True
    
    # Add a pipe and pass it
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    game.bird.x = 360
    game.bird.y = 300
    game.step()  # Trigger scoring
    
    # Remove the pipe (simulate it going off screen)
    game.pipes.clear()
    
    # Step to trigger completion
    game.step()
    
    # Game should be completed
    assert game.state == 'completed'