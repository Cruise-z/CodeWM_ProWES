"""
Automated tests for the Flappy Bird game implementation.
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
    """Test Bird initialization with default values."""
    bird = Bird(x=100, y=300, width=34, height=24)
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 34
    assert bird.height == 24
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100, y=300, width=34, height=24)
    initial_vy = bird.vy
    bird.flap()
    assert bird.vy == initial_vy - bird.flap_impulse


def test_bird_apply_gravity():
    """Test Bird apply_gravity method."""
    bird = Bird(x=100, y=300, width=34, height=24)
    initial_vy = bird.vy
    gravity = 0.5
    bird.apply_gravity(gravity)
    assert bird.vy == initial_vy + gravity


def test_bird_update_position():
    """Test Bird update_position method."""
    bird = Bird(x=100, y=300, width=34, height=24)
    initial_y = bird.y
    initial_vy = bird.vy
    bird.update_position()
    assert bird.y == initial_y + initial_vy


def test_bird_bounds():
    """Test Bird bounds calculation."""
    bird = Bird(x=100, y=300, width=34, height=24)
    left, top, right, bottom = bird.bounds()
    assert left == 100
    assert top == 300
    assert right == 134
    assert bottom == 324


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100, y=300, width=34, height=24)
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
    """Test Pipe initialization."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe move method."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    initial_x = pipe.x
    dx = 3.0
    pipe.move(dx)
    assert pipe.x == initial_x - dx


def test_pipe_gap_bounds():
    """Test Pipe gap_bounds calculation."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 200 - 150 / 2
    assert gap_bottom == 200 + 150 / 2


def test_pipe_body_regions():
    """Test Pipe body_regions calculation."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    upper_rect, lower_rect = pipe.body_regions(world_height=600)
    expected_upper_bottom = 200 - 150 / 2
    expected_lower_top = 200 + 150 / 2
    assert upper_rect == (300, 0, 360, expected_upper_bottom)
    assert lower_rect == (300, expected_lower_top, 360, 600)


def test_collision_rects_intersect():
    """Test rectangle intersection function."""
    # Non-intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (15, 15, 25, 25)
    assert rects_intersect(rect_a, rect_b) is False

    # Intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b) is True

    # Touching rectangles (edge case)
    rect_a = (0, 0, 10, 10)
    rect_b = (10, 0, 20, 10)
    assert rects_intersect(rect_a, rect_b) is False


def test_collision_bird_hits_boundary():
    """Test bird hits boundary collision detection."""
    bird = Bird(x=100, y=300, width=34, height=24)
    world_height = 600

    # Test top boundary collision
    bird.y = 0
    assert bird_hits_boundary(bird, world_height) is True

    # Test bottom boundary collision
    bird.y = world_height - bird.height
    assert bird_hits_boundary(bird, world_height) is True

    # Test no boundary collision
    bird.y = 100
    assert bird_hits_boundary(bird, world_height) is False


def test_collision_bird_hits_pipe():
    """Test bird hits pipe collision detection."""
    bird = Bird(x=100, y=300, width=34, height=24)
    pipe = Pipe(x=100, width=60, gap_y=200, gap_size=150)
    world_height = 600

    # Test collision with upper pipe
    bird.x = 100
    bird.y = 100
    assert bird_hits_pipe(bird, pipe, world_height) is True

    # Test collision with lower pipe
    bird.x = 100
    bird.y = 300
    assert bird_hits_pipe(bird, pipe, world_height) is True

    # Test no collision
    bird.x = 200
    bird.y = 200
    assert bird_hits_pipe(bird, pipe, world_height) is False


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
    assert game.bird is not None
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test Game add_pipe method."""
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


def test_game_step_without_collision():
    """Test Game step method without collisions."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    game.bird.x = 100
    game.bird.y = 300
    game.bird.vy = 0

    initial_score = game.score
    initial_bird_y = game.bird.y
    initial_pipe_x = game.pipes[0].x

    game.step()

    # Bird should fall due to gravity
    assert game.bird.y > initial_bird_y
    # Pipe should move left
    assert game.pipes[0].x < initial_pipe_x
    # Score should not change
    assert game.score == initial_score
    # Game should still be running
    assert game.state == 'running'


def test_game_flap():
    """Test Game flap method."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    initial_vy = game.bird.vy
    game.flap()
    assert game.bird.vy == initial_vy - game.bird.flap_impulse


def test_game_collision_with_boundary():
    """Test Game collision with boundary."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    # Position bird at the bottom boundary
    game.bird.y = game.world_height - game.bird.height
    game.bird.vy = 0

    game.step()
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_collision_with_pipe():
    """Test Game collision with pipe."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    game.add_pipe(x=100, width=60, gap_y=200, gap_size=150)
    # Position bird to hit pipe
    game.bird.x = 100
    game.bird.y = 100
    game.bird.vy = 0

    game.step()
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_scoring():
    """Test Game scoring mechanism."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    game.add_pipe(x=100, width=60, gap_y=200, gap_size=150)
    game.bird.x = 150  # Passed the pipe's right edge
    game.bird.y = 200
    game.bird.vy = 0

    game.step()
    assert game.score == 1
    assert game.pipes[0].scored is True


def test_game_reset():
    """Test Game reset functionality."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    game.bird.x = 100
    game.bird.y = 300
    game.bird.vy = 5
    game.bird.alive = False
    game.bird.collided = True
    game.score = 10
    game.state = 'game_over'

    game.reset()

    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'


def test_game_get_state():
    """Test Game get_state method."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    game.bird.x = 100
    game.bird.y = 300
    game.bird.vy = 0
    game.score = 5

    state = game.get_state()

    assert state['bird']['x'] == 100
    assert state['bird']['y'] == 300
    assert state['bird']['vy'] == 0
    assert state['score'] == 5
    assert state['state'] == 'running'
    assert len(state['pipes']) == 1
    assert state['pipes'][0]['x'] == 300
    assert state['pipes'][0]['width'] == 60
    assert state['pipes'][0]['gap_y'] == 200
    assert state['pipes'][0]['gap_size'] == 150