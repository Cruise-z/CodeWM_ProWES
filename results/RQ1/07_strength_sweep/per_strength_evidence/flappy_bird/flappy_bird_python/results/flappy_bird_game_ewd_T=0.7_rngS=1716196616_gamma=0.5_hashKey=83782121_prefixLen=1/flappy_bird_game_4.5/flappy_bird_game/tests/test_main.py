"""
Tests for the Flappy Bird game implementation.
These tests cover the deterministic behavior of the game mechanics
without any GUI or real-time input dependencies.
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
    bird = Bird(x=100, y=300, width=30, height=20)
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test Bird flap behavior."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_vy = bird.vy
    bird.flap()
    assert bird.vy == initial_vy - bird.flap_impulse


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_vy = bird.vy
    gravity = 0.5
    bird.apply_gravity(gravity)
    assert bird.vy == initial_vy + gravity


def test_bird_update_position():
    """Test Bird position update with velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_y = bird.y
    initial_vy = bird.vy
    bird.update_position()
    assert bird.y == initial_y + initial_vy


def test_bird_bounds():
    """Test Bird boundary calculation."""
    bird = Bird(x=100, y=300, width=30, height=20)
    left, top, right, bottom = bird.bounds()
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 320


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100, y=300, width=30, height=20)
    bird.vy = 5
    bird.alive = False
    bird.reset(x=200, y=400)
    assert bird.x == 200
    assert bird.y == 400
    assert bird.vy == 0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe initialization."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    initial_x = pipe.x
    dx = 3.0
    pipe.move(dx)
    assert pipe.x == initial_x - dx


def test_pipe_gap_bounds():
    """Test Pipe gap boundary calculation."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250 - 150 / 2
    assert gap_bottom == 250 + 150 / 2


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    upper_rect, lower_rect = pipe.body_regions(world_height=600)
    # Upper pipe rectangle
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0   # top
    assert upper_rect[2] == 350  # right
    assert upper_rect[3] == 175  # bottom (gap_y - gap_size/2)
    # Lower pipe rectangle
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == 425  # top (gap_y + gap_size/2)
    assert lower_rect[2] == 350  # right
    assert lower_rect[3] == 600  # bottom


def test_collision_rects_intersect():
    """Test rectangle intersection logic."""
    # Rectangles intersect
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b) is True

    # Rectangles don't intersect
    rect_a = (0, 0, 5, 5)
    rect_b = (6, 6, 10, 10)
    assert rects_intersect(rect_a, rect_b) is False

    # One rectangle inside another
    rect_a = (0, 0, 10, 10)
    rect_b = (2, 2, 8, 8)
    assert rects_intersect(rect_a, rect_b) is True


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    # Bird hits top boundary
    bird = Bird(x=100, y=0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True

    # Bird hits bottom boundary
    bird = Bird(x=100, y=580, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True

    # Bird within boundaries
    bird = Bird(x=100, y=300, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is False


def test_collision_bird_hits_pipe():
    """Test bird pipe collision detection."""
    # Bird collides with upper pipe
    bird = Bird(x=320, y=170, width=30, height=20)
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is True

    # Bird collides with lower pipe
    bird = Bird(x=320, y=430, width=30, height=20)
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is True

    # Bird does not collide with pipe
    bird = Bird(x=320, y=300, width=30, height=20)
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_initialization():
    """Test Game initialization."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 3.0
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.pipes == []
    assert game.score == 0
    assert game.state == "running"
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding a pipe to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    pipe = game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_basic():
    """Test basic game stepping functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    # Add a pipe to prevent game completion
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    initial_y = game.bird.y
    initial_vy = game.bird.vy
    initial_score = game.score
    
    game.step()
    
    # Bird should fall due to gravity
    assert game.bird.y > initial_y
    # Velocity should increase due to gravity
    assert game.bird.vy > initial_vy
    # Score should not change
    assert game.score == initial_score
    # Game should still be running
    assert game.state == "running"


def test_game_flap():
    """Test bird flap action."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    initial_vy = game.bird.vy
    game.flap()
    assert game.bird.vy == initial_vy - game.bird.flap_impulse


def test_game_scoring():
    """Test scoring mechanism."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    # Add a pipe that bird will pass through
    pipe = game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    # Move bird to pass through the pipe
    game.bird.x = 325  # Just after pipe's x position
    game.bird.y = 250  # Center of gap
    # Advance to trigger scoring
    for _ in range(5):
        game.step()
        
    # Bird should have passed the pipe
    assert game.score == 1
    # Pipe should now be marked as scored
    assert pipe.scored is True


def test_game_collision_with_boundary():
    """Test game ends when bird hits boundary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    # Force bird to hit bottom boundary
    game.bird.y = 590  # Just above bottom
    # Apply gravity to make bird go below boundary
    for _ in range(10):
        game.step()
        
    assert game.state == "game_over"
    assert game.bird.collided is True


def test_game_collision_with_pipe():
    """Test game ends when bird hits a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    # Add a pipe that bird will hit
    pipe = game.add_pipe(x=120, width=50, gap_y=300, gap_size=150)
    # Position bird to hit pipe
    game.bird.x = 130  # Inside pipe's x position
    game.bird.y = 300  # Center of gap, should hit pipe body
    
    # Take a few steps to trigger collision
    for _ in range(10):
        game.step()
        
    assert game.state == "game_over"
    assert game.bird.collided is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    # Modify game state
    game.score = 5
    game.state = "game_over"
    # Add a pipe
    pipe = game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    # Flap to change bird velocity
    game.flap()
    
    # Reset the game
    game.reset()
    
    # Check reset conditions
    assert game.score == 0
    assert game.state == "running"
    assert game.pipes == []
    # Bird should be back to initial position and velocity
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_game_completion_when_no_active_pipes():
    """Test game completes when end_when_no_pipes is True and no active pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.end_when_no_pipes = True
    # Add a pipe that will move off screen
    pipe = game.add_pipe(x=100, width=50, gap_y=250, gap_size=150)
    # Move the pipe off screen
    pipe.x = -60  # Off screen to the left
    
    # Advance several steps to trigger pipe removal
    for _ in range(20):
        game.step()
        
    # Game should complete since no active pipes left and end_when_no_pipes is True
    assert game.state == "completed"