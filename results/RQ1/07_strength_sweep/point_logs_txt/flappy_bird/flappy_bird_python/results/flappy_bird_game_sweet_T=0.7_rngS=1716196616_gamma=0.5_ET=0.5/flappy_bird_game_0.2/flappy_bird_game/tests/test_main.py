"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game mechanics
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
    """Test Bird flap impulse behavior."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_vy = bird.vy
    bird.flap()
    assert bird.vy == initial_vy - bird.flap_impulse


def test_bird_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_vy = bird.vy
    gravity = 0.5
    bird.apply_gravity(gravity)
    assert bird.vy == initial_vy + gravity


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_x, initial_y = bird.x, bird.y
    initial_vy = bird.vy
    bird.update_position()
    assert bird.x == initial_x
    assert bird.y == initial_y + initial_vy


def test_bird_boundaries():
    """Test Bird boundary collision detection."""
    # Test bottom boundary
    bird = Bird(x=100, y=600, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Test top boundary
    bird = Bird(x=100, y=0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Test within bounds
    bird = Bird(x=100, y=300, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is False


def test_pipe_initialization():
    """Test Pipe initialization with given parameters."""
    pipe = Pipe(x=200, width=50, gap_y=200, gap_size=150)
    assert pipe.x == 200
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_movement():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=200, width=50, gap_y=200, gap_size=150)
    initial_x = pipe.x
    dx = 2.0
    pipe.move(dx)
    assert pipe.x == initial_x - dx


def test_pipe_gap_bounds():
    """Test Pipe gap boundary calculation."""
    pipe = Pipe(x=200, width=50, gap_y=200, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 200 - 150 / 2
    assert gap_bottom == 200 + 150 / 2


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=200, width=50, gap_y=200, gap_size=150)
    upper_rect, lower_rect = pipe.body_regions(600)
    # Upper pipe rect: (x, 0, x + width, gap_top)
    expected_upper = (200, 0, 250, 125)
    # Lower pipe rect: (x, gap_bottom, x + width, world_height)
    expected_lower = (200, 375, 250, 600)
    assert upper_rect == expected_upper
    assert lower_rect == expected_lower


def test_rectangles_intersection():
    """Test rectangle intersection logic."""
    # Rectangles intersect
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b) is True
    
    # Rectangles don't intersect
    rect_a = (0, 0, 5, 5)
    rect_b = (10, 10, 15, 15)
    assert rects_intersect(rect_a, rect_b) is False
    
    # One rectangle inside another
    rect_a = (0, 0, 20, 20)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b) is True


def test_bird_pipe_collision():
    """Test Bird-Pipe collision detection."""
    # Bird collides with upper pipe
    bird = Bird(x=225, y=100, width=30, height=20)
    pipe = Pipe(x=200, width=50, gap_y=200, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird collides with lower pipe
    bird = Bird(x=225, y=500, width=30, height=20)
    pipe = Pipe(x=200, width=50, gap_y=200, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird does not collide
    bird = Bird(x=100, y=300, width=30, height=20)
    pipe = Pipe(x=200, width=50, gap_y=200, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_initialization():
    """Test Game initialization with default parameters."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 2.0
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.pipes == []
    assert game.score == 0
    assert game.state == "running"
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding a pipe to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    pipe = game.add_pipe(x=200, width=50, gap_y=200, gap_size=150)
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 200
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_step_without_pipes():
    """Test Game step when no pipes are present."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    initial_y = game.bird.y
    initial_vy = game.bird.vy
    
    game.step()
    
    # Bird should fall due to gravity
    assert game.bird.y > initial_y
    assert game.bird.vy > initial_vy
    assert game.state == "running"


def test_game_step_with_pipes():
    """Test Game step with pipes present."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=200, width=50, gap_y=200, gap_size=150)
    
    # Move bird up to avoid pipes
    game.flap()
    game.step()
    
    # Should still be running
    assert game.state == "running"
    assert game.score == 0


def test_game_flap():
    """Test Game flap functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    initial_vy = game.bird.vy
    game.flap()
    assert game.bird.vy == initial_vy - game.bird.flap_impulse


def test_game_collision_detection():
    """Test Game collision detection with boundaries."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Make bird hit bottom boundary
    game.bird.y = 600  # Just at the boundary
    game.step()
    
    assert game.state == "game_over"
    assert game.bird.collided is True


def test_game_scoring():
    """Test Game scoring when bird passes a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    pipe = game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    
    # Position bird to pass the pipe
    game.bird.x = 125  # Past the pipe's right edge
    game.bird.y = 150  # In the gap
    
    game.step()
    
    # Score should increment
    assert game.score == 1
    assert pipe.scored is True


def test_game_reset():
    """Test Game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=200, width=50, gap_y=200, gap_size=150)
    game.flap()
    game.step()
    
    # Change state to simulate game progression
    game.bird.y = 600  # Trigger game over
    game.step()
    
    # Reset the game
    game.reset()
    
    # Verify reset conditions
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.pipes == []
    assert game.score == 0
    assert game.state == "running"


def test_game_get_state():
    """Test Game get_state method."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    state = game.get_state()
    
    expected_keys = {'bird', 'pipes', 'score', 'game_over', 'completed'}
    assert set(state.keys()) >= expected_keys
    assert state['bird']['x'] == 100
    assert state['bird']['y'] == 300
    assert state['bird']['vy'] == 0
    assert state['pipes'] == []
    assert state['score'] == 0
    assert state['game_over'] is False
    assert state['completed'] is False