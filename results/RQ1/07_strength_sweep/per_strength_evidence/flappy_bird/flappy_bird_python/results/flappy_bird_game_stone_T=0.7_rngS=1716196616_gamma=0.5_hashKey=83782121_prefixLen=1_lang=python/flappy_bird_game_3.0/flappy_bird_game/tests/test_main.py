"""
Tests for the Flappy Bird game implementation.
These tests cover the deterministic, step-based API of the game.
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
    bird = Bird(x=100, y=300, width=30, height=30)
    assert bird.x == 100
    assert bird.y == 300
    assert bird.width == 30
    assert bird.height == 30
    assert bird.alive is True
    assert bird.collided is False
    assert bird.vy == 0.0


def test_bird_flap():
    """Test Bird flap behavior."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_vy = bird.vy
    bird.flap()
    assert bird.vy == initial_vy - bird.flap_impulse


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_vy = bird.vy
    gravity = 0.5
    bird.apply_gravity(gravity)
    assert bird.vy == initial_vy + gravity


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_y = bird.y
    initial_vy = bird.vy
    bird.update_position()
    assert bird.y == initial_y + initial_vy


def test_bird_bounds():
    """Test Bird boundary calculation."""
    bird = Bird(x=100, y=300, width=30, height=30)
    left, top, right, bottom = bird.bounds()
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 330


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100, y=300, width=30, height=30)
    bird.vy = 5.0
    bird.alive = False
    bird.reset(x=200, y=400)
    assert bird.x == 200
    assert bird.y == 400
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe initialization."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    initial_x = pipe.x
    pipe.move(dx=-3.0)
    assert pipe.x == initial_x - 3.0


def test_pipe_gap_bounds():
    """Test Pipe gap boundary calculation."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250 - 150 / 2
    assert gap_bottom == 250 + 150 / 2


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    upper_rect, lower_rect = pipe.body_regions(world_height=600)
    # Upper pipe region
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0   # top
    assert upper_rect[2] == 360  # right
    assert upper_rect[3] == 175  # bottom (gap_y - gap_size/2)
    # Lower pipe region
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == 425  # top (gap_y + gap_size/2)
    assert lower_rect[2] == 360  # right
    assert lower_rect[3] == 600  # bottom


def test_collision_rects_intersect():
    """Test rectangle intersection logic."""
    # Intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b) is True

    # Non-intersecting rectangles
    rect_a = (0, 0, 5, 5)
    rect_b = (10, 10, 15, 15)
    assert rects_intersect(rect_a, rect_b) is False

    # Touching rectangles (should not intersect)
    rect_a = (0, 0, 5, 5)
    rect_b = (5, 5, 10, 10)
    assert rects_intersect(rect_a, rect_b) is False


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    # Bird within bounds
    bird = Bird(x=100, y=300, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is False

    # Bird hitting bottom
    bird = Bird(x=100, y=600, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is True

    # Bird hitting top
    bird = Bird(x=100, y=0, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is True


def test_collision_bird_hits_pipe():
    """Test bird-pipe collision detection."""
    # Bird not colliding with pipe
    bird = Bird(x=100, y=100, width=30, height=30)
    pipe = Pipe(x=200, width=60, gap_y=250, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is False

    # Bird colliding with upper pipe
    bird = Bird(x=220, y=100, width=30, height=30)
    pipe = Pipe(x=200, width=60, gap_y=250, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is True

    # Bird colliding with lower pipe
    bird = Bird(x=220, y=400, width=30, height=30)
    pipe = Pipe(x=200, width=60, gap_y=250, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is True

    # Bird passing through gap (no collision)
    bird = Bird(x=220, y=250, width=30, height=30)
    pipe = Pipe(x=200, width=60, gap_y=250, gap_size=150)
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
    assert game.state == 'running'
    assert game.end_when_no_pipes is True


def test_game_add_pipe():
    """Test adding a pipe to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_basic():
    """Test basic game stepping functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    initial_y = game.bird.y
    initial_vy = game.bird.vy
    
    game.step()
    
    # Bird should fall due to gravity
    assert game.bird.y > initial_y
    assert game.bird.vy > initial_vy


def test_game_flap():
    """Test bird flap action."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    initial_vy = game.bird.vy
    game.flap()
    assert game.bird.vy < initial_vy


def test_game_step_with_pipe():
    """Test game step with pipe present."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Move pipe to trigger collision
    pipe.x = 100
    pipe.active = True
    
    # Advance a few steps until collision
    for _ in range(10):
        game.step()
        if game.state == 'game_over':
            break
    
    assert game.state == 'game_over'


def test_game_scoring():
    """Test scoring logic."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    pipe = game.add_pipe(x=100, width=60, gap_y=250, gap_size=150)
    
    # Simulate bird passing through pipe
    game.bird.x = 150  # Past the pipe
    game.bird.y = 250  # Within gap
    
    # Advance steps to trigger scoring
    for _ in range(20):
        game.step()
        if game.score == 1:
            break
    
    assert game.score == 1
    assert pipe.scored is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    game.bird.x = 500
    game.score = 10
    game.state = 'game_over'
    
    game.reset()
    
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0.0
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'


def test_game_get_state():
    """Test getting game state dictionary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    state = game.get_state()
    
    expected_keys = {'bird_x', 'bird_y', 'bird_velocity', 'pipes', 'score', 'game_over', 'completed'}
    assert set(state.keys()) == expected_keys
    assert state['bird_x'] == 100
    assert state['bird_y'] == 300
    assert state['bird_velocity'] == 0.0
    assert state['pipes'] == []
    assert state['score'] == 0
    assert state['game_over'] is False
    assert state['completed'] is False