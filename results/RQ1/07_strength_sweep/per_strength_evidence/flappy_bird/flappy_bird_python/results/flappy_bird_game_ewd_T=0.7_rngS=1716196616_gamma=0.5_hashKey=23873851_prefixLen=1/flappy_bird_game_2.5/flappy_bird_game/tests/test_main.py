"""
Test suite for the Flappy Bird game implementation.
Tests cover core game mechanics including initialization, physics, collisions, scoring, and reset.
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
    """Test Bird object initialization and basic properties."""
    bird = Bird(x=100, y=300, width=30, height=30)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 30
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test Bird flap impulse behavior."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_vy = bird.vy
    
    bird.flap()
    
    assert bird.vy == initial_vy - bird.flap_impulse


def test_bird_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_vy = bird.vy
    gravity = 0.5
    
    bird.apply_gravity(gravity)
    
    assert bird.vy == initial_vy + gravity


def test_bird_update_position():
    """Test Bird position update after gravity and flap."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_x, initial_y = bird.x, bird.y
    initial_vy = 0
    
    # Apply gravity
    bird.apply_gravity(0.5)
    assert bird.vy == initial_vy + 0.5
    
    # Update position
    bird.update_position()
    assert bird.y == initial_y + bird.vy


def test_bird_boundaries():
    """Test Bird boundary collision detection."""
    # Top boundary
    bird = Bird(x=100, y=0, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bottom boundary
    bird = Bird(x=100, y=600, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is True
    
    # Within boundaries
    bird = Bird(x=100, y=300, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is False


def test_pipe_initialization():
    """Test Pipe object initialization and properties."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_movement():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    initial_x = pipe.x
    
    pipe.move(-2.0)
    
    assert pipe.x == initial_x - 2.0


def test_pipe_gap_bounds():
    """Test Pipe gap boundary calculation."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250 - 150 / 2
    assert gap_bottom == 250 + 150 / 2


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(600)
    
    # Upper pipe rectangle (top to gap_top)
    expected_upper = (300, 0, 360, 175)
    assert upper_rect == expected_upper
    
    # Lower pipe rectangle (gap_bottom to bottom)
    expected_lower = (300, 425, 360, 600)
    assert lower_rect == expected_lower


def test_rects_intersect():
    """Test rectangle intersection logic."""
    # Intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b) is True
    
    # Non-intersecting rectangles
    rect_a = (0, 0, 5, 5)
    rect_b = (10, 10, 15, 15)
    assert rects_intersect(rect_a, rect_b) is False
    
    # Touching edges
    rect_a = (0, 0, 5, 5)
    rect_b = (5, 0, 10, 5)
    assert rects_intersect(rect_a, rect_b) is False


def test_game_initialization():
    """Test Game object initialization."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 2.0
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.pipes == []
    assert game.score == 0
    assert game.state == "running"
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_without_pipes():
    """Test stepping without pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Initial state
    assert game.bird.alive is True
    assert game.state == "running"
    
    # Step once
    game.step()
    
    # Bird should fall due to gravity
    assert game.bird.y > 300
    assert game.bird.vy > 0
    assert game.state == "running"


def test_game_step_with_collision():
    """Test game step resulting in boundary collision."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Position bird at bottom boundary
    game.bird.y = 600 - game.bird.height
    
    # Step until collision
    game.step()
    
    assert game.bird.collided is True
    assert game.state == "game_over"


def test_game_flap():
    """Test game flap functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    initial_vy = game.bird.vy
    
    game.flap()
    
    assert game.bird.vy == initial_vy - game.bird.flap_impulse


def test_game_scoring():
    """Test scoring when bird passes a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = 360  # Past the pipe's right edge
    
    # Step to trigger scoring
    game.step()
    
    # Score should be incremented
    assert game.score == 1
    assert pipe.scored is True


def test_game_reset():
    """Test resetting the game state."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Move bird and score
    game.bird.x = 360
    game.step()
    
    # Verify state change
    assert game.score == 1
    assert pipe.scored is True
    assert game.state == "running"
    
    # Reset game
    game.reset()
    
    # State should be back to initial
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.pipes == []
    assert game.score == 0
    assert game.state == "running"


def test_game_completion():
    """Test game completion when no pipes remain and end_when_no_pipes is True."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.end_when_no_pipes = True
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Move pipe off screen
    pipe.x = -pipe.width
    
    # Step to trigger pipe removal
    game.step()
    
    # Game should be completed
    assert game.state == "completed"