"""
Test suite for the Flappy Bird game implementation.
This module tests the deterministic behavior of the game mechanics
using pytest.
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
    bird = Bird(x=100, y=300, width=30, height=30)
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 30
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test Bird flap functionality."""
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
    bird.vy = 5.0
    bird.update_position()
    assert bird.y == initial_y + bird.vy


def test_bird_bounds():
    """Test Bird bounding box calculation."""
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
    bird.collided = True
    bird.reset(x=200, y=400)
    assert bird.x == 200
    assert bird.y == 400
    assert bird.vy == 0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe initialization with default values."""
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
    dx = 3.0
    pipe.move(dx)
    assert pipe.x == initial_x + dx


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
    expected_upper_bottom = 200 - 150 / 2
    expected_lower_top = 200 + 150 / 2
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0   # top
    assert upper_rect[2] == 360  # right
    assert upper_rect[3] == expected_upper_bottom  # bottom
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == expected_lower_top  # top
    assert lower_rect[2] == 360  # right
    assert lower_rect[3] == 600  # bottom


def test_collision_rects_intersect():
    """Test rectangle intersection logic."""
    # Non-intersecting rectangles
    a = (0, 0, 10, 10)
    b = (15, 15, 25, 25)
    assert rects_intersect(a, b) is False
    
    # Intersecting rectangles
    a = (0, 0, 10, 10)
    b = (5, 5, 15, 15)
    assert rects_intersect(a, b) is True
    
    # Touching edges
    a = (0, 0, 10, 10)
    b = (10, 0, 20, 10)
    assert rects_intersect(a, b) is False  # Not intersecting by definition


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    bird = Bird(x=100, y=300, width=30, height=30)
    world_height = 600
    
    # Within boundaries
    assert bird_hits_boundary(bird, world_height) is False
    
    # Hit bottom boundary
    bird.y = world_height
    assert bird_hits_boundary(bird, world_height) is True
    
    # Hit top boundary
    bird.y = 0
    bird.x = 100
    assert bird_hits_boundary(bird, world_height) is True


def test_collision_bird_hits_pipe():
    """Test bird-pipe collision detection."""
    bird = Bird(x=100, y=300, width=30, height=30)
    pipe = Pipe(x=90, width=60, gap_y=200, gap_size=150)
    world_height = 600
    
    # Bird above pipe gap - no collision
    bird.y = 100
    assert bird_hits_pipe(bird, pipe, world_height) is False
    
    # Bird below pipe gap - no collision
    bird.y = 400
    assert bird_hits_pipe(bird, pipe, world_height) is False
    
    # Bird within pipe gap - collision
    bird.y = 200
    assert bird_hits_pipe(bird, pipe, world_height) is True
    
    # Bird collides with upper pipe segment
    bird.y = 100
    bird.x = 120
    assert bird_hits_pipe(bird, pipe, world_height) is True
    
    # Bird collides with lower pipe segment
    bird.y = 350
    bird.x = 120
    assert bird_hits_pipe(bird, pipe, world_height) is True


def test_game_initialization():
    """Test Game initialization with default values."""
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
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    pipe = game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_step_without_pipes():
    """Test game step when no pipes exist."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    initial_score = game.score
    initial_state = game.state
    game.step()
    assert game.score == initial_score
    assert game.state == initial_state


def test_game_flap():
    """Test game flap action."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    # Add a pipe to make sure the bird doesn't collide immediately
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    initial_vy = game.bird.vy
    game.flap()
    assert game.bird.vy == initial_vy - game.bird.flap_impulse


def test_game_step_with_movement():
    """Test game step with bird movement and pipe movement."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Initial state
    initial_bird_y = game.bird.y
    initial_pipe_x = game.pipes[0].x
    
    # Step the game
    game.step()
    
    # Bird should fall due to gravity
    assert game.bird.y > initial_bird_y
    
    # Pipe should move left
    assert game.pipes[0].x < initial_pipe_x


def test_game_scoring():
    """Test game scoring logic."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = 350  # Past the pipe's right edge
    game.bird.y = 200  # Within the gap
    
    # Step until the bird passes the pipe
    for _ in range(20):
        game.step()
        if game.state != 'running':
            break
    
    # Should have scored
    assert game.score == 1


def test_game_collision_detection():
    """Test game collision detection."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Position bird to hit pipe
    game.bird.x = 320  # Within pipe horizontally
    game.bird.y = 200  # Within pipe vertically (should hit)
    
    # Step until collision
    for _ in range(20):
        game.step()
        if game.state != 'running':
            break
    
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add pipes and score
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    game.score = 5
    game.state = 'game_over'
    
    # Reset the game
    game.reset()
    
    # All should be reset to initial state
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.bird.x == 100  # Default bird position
    assert game.bird.y == 300  # Default bird position
    assert game.bird.vy == 0  # Default bird velocity


def test_game_get_state():
    """Test game state retrieval."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    state = game.get_state()
    assert 'score' in state
    assert 'state' in state
    assert state['score'] == 0
    assert state['state'] == 'running'