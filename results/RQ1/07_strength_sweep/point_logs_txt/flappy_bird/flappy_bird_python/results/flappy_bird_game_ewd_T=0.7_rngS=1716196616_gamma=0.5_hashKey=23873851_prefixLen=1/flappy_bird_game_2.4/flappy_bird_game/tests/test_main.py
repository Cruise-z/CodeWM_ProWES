"""
Test suite for the Flappy Bird game implementation.
Tests cover core game logic including initialization, physics, collisions, scoring, and reset functionality.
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
    """Test Bird object initialization with default values."""
    bird = Bird(x=100, y=300, width=30, height=20)
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test Bird flap impulse behavior."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_vy = bird.vy
    bird.flap()
    assert bird.vy == initial_vy - bird.flap_impulse


def test_bird_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_y = bird.y
    initial_vy = bird.vy
    gravity = 0.5
    
    bird.apply_gravity(gravity)
    assert bird.vy == initial_vy + gravity
    assert bird.y == initial_y + bird.vy


def test_bird_update_position():
    """Test Bird position update after gravity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_y = bird.y
    initial_vy = bird.vy
    
    bird.update_position()
    assert bird.y == initial_y + initial_vy


def test_bird_bounds():
    """Test Bird bounding box calculation."""
    bird = Bird(x=100, y=300, width=30, height=20)
    left, top, right, bottom = bird.bounds()
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 320


def test_bird_reset():
    """Test Bird reset to initial state."""
    bird = Bird(x=100, y=300, width=30, height=20)
    bird.vy = 5
    bird.alive = False
    bird.collided = True
    
    bird.reset(x=200, y=400)
    assert bird.x == 200
    assert bird.y == 400
    assert bird.vy == 0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe object initialization."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    initial_x = pipe.x
    dx = 2.0
    
    pipe.move(dx)
    assert pipe.x == initial_x - dx


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 200 - 150 / 2
    assert gap_bottom == 200 + 150 / 2


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    world_height = 600
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper pipe region (from top to gap_top)
    expected_upper_left = 300
    expected_upper_top = 0
    expected_upper_right = 360
    expected_upper_bottom = 125  # 200 - 150/2
    
    assert upper_rect[0] == expected_upper_left
    assert upper_rect[1] == expected_upper_top
    assert upper_rect[2] == expected_upper_right
    assert upper_rect[3] == expected_upper_bottom
    
    # Lower pipe region (from gap_bottom to bottom)
    expected_lower_left = 300
    expected_lower_top = 475  # 200 + 150/2
    expected_lower_right = 360
    expected_lower_bottom = 600
    
    assert lower_rect[0] == expected_lower_left
    assert lower_rect[1] == expected_lower_top
    assert lower_rect[2] == expected_lower_right
    assert lower_rect[3] == expected_lower_bottom


def test_collision_rects_intersect():
    """Test rectangle intersection logic."""
    # Non-intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (15, 15, 25, 25)
    assert rects_intersect(rect_a, rect_b) is False
    
    # Intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b) is True
    
    # Touching edges (should not intersect)
    rect_a = (0, 0, 10, 10)
    rect_b = (10, 0, 20, 10)
    assert rects_intersect(rect_a, rect_b) is False


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    bird = Bird(x=100, y=300, width=30, height=20)
    world_height = 600
    
    # Inside boundaries
    assert bird_hits_boundary(bird, world_height) is False
    
    # Top boundary collision
    bird.y = -10
    assert bird_hits_boundary(bird, world_height) is True
    
    # Bottom boundary collision
    bird.y = world_height
    assert bird_hits_boundary(bird, world_height) is True


def test_collision_bird_hits_pipe():
    """Test bird-pipe collision detection."""
    bird = Bird(x=100, y=300, width=30, height=20)
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # No collision case (bird far from pipe)
    assert bird_hits_pipe(bird, pipe, 600) is False
    
    # Collision with upper pipe
    bird.x = 320
    bird.y = 100
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Collision with lower pipe
    bird.x = 320
    bird.y = 400
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_game_initialization():
    """Test Game object initialization."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 2.0
    assert game.bird is not None
    assert len(game.pipes) == 0
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    pipe = game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    assert len(game.pipes) == 1
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_step_no_pipes():
    """Test game step with no pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Step forward multiple times
    for _ in range(5):
        game.step()
    
    # Check state remains running and bird moves due to gravity
    assert game.state == 'running'
    assert game.bird.y > 300  # Bird should fall due to gravity


def test_game_step_with_pipes():
    """Test game step with pipes present."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Move bird up to avoid pipe
    game.bird.y = 150
    game.bird.vy = -5
    
    # Step until pipe passes
    for _ in range(20):
        game.step()
        # Check bird doesn't hit the pipe yet
        assert game.state == 'running'
        assert game.bird.collided is False
    
    # Continue stepping past pipe
    for _ in range(20):
        game.step()
        # Check bird still alive and score increased
        if game.pipes[0].scored:
            assert game.score == 1
            break


def test_game_flap():
    """Test bird flap action."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    initial_vy = game.bird.vy
    game.flap()
    assert game.bird.vy == initial_vy - game.bird.flap_impulse


def test_game_scoring():
    """Test scoring when bird passes pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Position bird to pass pipe
    game.bird.x = 360  # Past pipe's right edge
    game.bird.y = 200  # In gap
    
    # Step to trigger scoring
    game.step()
    assert pipe.scored is True
    assert game.score == 1


def test_game_collision_detection():
    """Test game collision detection with pipes and boundaries."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Position bird to hit pipe
    game.bird.x = 320
    game.bird.y = 100  # Top pipe
    
    # Step to trigger collision
    game.step()
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe and advance game
    pipe = game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    game.bird.y = 100
    game.bird.vy = -5
    
    # Advance game
    for _ in range(10):
        game.step()
    
    # Verify state before reset
    assert game.state != 'running'
    assert game.score != 0
    
    # Reset game
    game.reset()
    
    # Verify reset state
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert len(game.pipes) == 0
    assert game.score == 0
    assert game.state == 'running'


def test_game_completion():
    """Test game completion when no pipes remain and end_when_no_pipes is True."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.end_when_no_pipes = True
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Move bird past pipe
    game.bird.x = 360
    game.bird.y = 200
    
    # Step until pipe is removed
    for _ in range(20):
        game.step()
        if not game.pipes:
            break
    
    assert game.state == 'completed'