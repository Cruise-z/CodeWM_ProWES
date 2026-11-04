"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game mechanics.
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
    """Test Bird initialization and basic properties."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    assert bird.x == 100.0
    assert bird.y == 300.0
    assert bird.width == 30
    assert bird.height == 30
    assert bird.alive is True
    assert bird.collided is False
    assert bird.vy == 0.0


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Initial state
    assert bird.vy == 0.0
    
    # Flap should apply impulse
    bird.flap()
    assert bird.vy == -8.0  # Default flap_impulse


def test_bird_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Apply gravity
    bird.apply_gravity(0.5)
    assert bird.vy == 0.5
    
    # Update position with new velocity
    bird.update_position()
    assert bird.y == 300.5


def test_bird_boundaries():
    """Test Bird boundary collision detection."""
    # Top boundary
    bird = Bird(x=100.0, y=0.0, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bottom boundary
    bird = Bird(x=100.0, y=600.0, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is True
    
    # Within boundaries
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is False


def test_pipe_initialization():
    """Test Pipe initialization and properties."""
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    
    assert pipe.x == 300.0
    assert pipe.width == 60
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_movement():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    
    # Move pipe
    pipe.move(-3.0)
    assert pipe.x == 297.0


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 200
    assert gap_bottom == 350


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(600)
    
    # Upper pipe region (from top to gap_top)
    assert upper_rect[0] == 300.0  # left
    assert upper_rect[1] == 0.0    # top
    assert upper_rect[2] == 360.0  # right
    assert upper_rect[3] == 200.0  # bottom
    
    # Lower pipe region (from gap_bottom to bottom)
    assert lower_rect[0] == 300.0  # left
    assert lower_rect[1] == 350.0  # top
    assert lower_rect[2] == 360.0  # right
    assert lower_rect[3] == 600.0  # bottom


def test_rects_intersect():
    """Test rectangle intersection logic."""
    # Overlapping rectangles
    rect1 = (0, 0, 10, 10)
    rect2 = (5, 5, 15, 15)
    assert rects_intersect(rect1, rect2) is True
    
    # Non-overlapping rectangles
    rect1 = (0, 0, 5, 5)
    rect2 = (10, 10, 15, 15)
    assert rects_intersect(rect1, rect2) is False
    
    # Touching edges
    rect1 = (0, 0, 5, 5)
    rect2 = (5, 0, 10, 5)
    assert rects_intersect(rect1, rect2) is False


def test_bird_hits_pipe():
    """Test Bird collision with Pipe."""
    bird = Bird(x=320.0, y=250.0, width=30, height=30)
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    
    # Bird hits upper pipe
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Move bird to safe area
    bird.y = 370.0  # Below gap
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_initialization():
    """Test Game initialization."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 3.0
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.bird.x == 100.0
    assert game.bird.y == 300.0
    assert game.bird.alive is True


def test_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    pipe = game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_step_without_pipes():
    """Test game step when no pipes are present."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial state
    assert game.state == 'running'
    
    # Step the game
    game.step()
    
    # Bird should fall due to gravity
    assert game.bird.y > 300.0
    assert game.state == 'running'


def test_game_flap():
    """Test game flap functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial velocity
    assert game.bird.vy == 0.0
    
    # Flap
    game.flap()
    
    # Velocity should change
    assert game.bird.vy == -8.0


def test_game_collision_with_boundary():
    """Test game over when bird hits boundary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Move bird to hit bottom boundary
    game.bird.y = 600.0
    game.bird.vy = 0.0
    
    # Step to trigger collision
    game.step()
    
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_collision_with_pipe():
    """Test game over when bird collides with pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe that bird will hit
    pipe = game.add_pipe(x=150, width=60, gap_y=200, gap_size=150)
    
    # Position bird to collide with pipe
    game.bird.x = 150
    game.bird.y = 250  # Inside pipe gap
    
    # Step to trigger collision
    game.step()
    
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_scoring():
    """Test scoring when bird passes a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=150, width=60, gap_y=200, gap_size=150)
    
    # Position bird to pass the pipe
    game.bird.x = 140  # Just before pipe
    game.bird.y = 300  # Center of gap
    
    # Step to trigger scoring
    game.step()
    
    # Score should be 1 now
    assert game.score == 1
    assert pipe.scored is True


def test_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and score
    pipe = game.add_pipe(x=150, width=60, gap_y=200, gap_size=150)
    game.bird.x = 140
    game.bird.y = 300
    game.step()  # Score
    
    # Verify initial state
    assert game.score == 1
    assert len(game.pipes) == 1
    assert game.state == 'running'
    
    # Reset game
    game.reset()
    
    # State should be reset
    assert game.score == 0
    assert len(game.pipes) == 0
    assert game.state == 'running'
    assert game.bird.x == 100.0
    assert game.bird.y == 300.0
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_end_when_no_pipes():
    """Test game completion when no pipes remain and end_when_no_pipes is True."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    game.end_when_no_pipes = True
    
    # Add a pipe and move it off screen
    pipe = game.add_pipe(x=-100, width=60, gap_y=200, gap_size=150)
    pipe.active = False  # Mark as inactive
    
    # Step to trigger completion check
    game.step()
    
    assert game.state == 'completed'