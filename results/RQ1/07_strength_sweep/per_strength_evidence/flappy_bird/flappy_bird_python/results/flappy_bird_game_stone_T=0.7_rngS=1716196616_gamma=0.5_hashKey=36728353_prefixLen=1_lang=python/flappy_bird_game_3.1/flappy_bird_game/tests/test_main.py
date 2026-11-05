"""
Tests for the Flappy Bird game implementation.
These tests cover the deterministic, step-based API of the game.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


def test_bird_initialization():
    """Test that Bird initializes with correct default values."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    assert bird.x == 100.0
    assert bird.y == 300.0
    assert bird.width == 30
    assert bird.height == 30
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test that Bird.flap applies the correct impulse."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    initial_velocity = bird.vy
    bird.flap()
    assert bird.vy == initial_velocity - bird.flap_impulse


def test_bird_apply_gravity():
    """Test that Bird.apply_gravity correctly updates velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    initial_velocity = bird.vy
    gravity = 0.5
    bird.apply_gravity(gravity)
    assert bird.vy == initial_velocity + gravity


def test_bird_update_position():
    """Test that Bird.update_position correctly updates position."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    initial_x, initial_y = bird.x, bird.y
    initial_velocity = bird.vy
    bird.update_position()
    assert bird.x == initial_x
    assert bird.y == initial_y + initial_velocity


def test_bird_bounds():
    """Test that Bird.bounds returns correct boundary tuple."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    left, top, right, bottom = bird.bounds()
    assert left == 100.0
    assert top == 300.0
    assert right == 130.0
    assert bottom == 330.0


def test_bird_reset():
    """Test that Bird.reset sets position and velocity correctly."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    bird.vy = 5.0
    bird.alive = False
    bird.collided = True
    bird.reset(x=200.0, y=400.0)
    assert bird.x == 200.0
    assert bird.y == 400.0
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test that Pipe initializes with correct default values."""
    pipe = Pipe(x=200.0, width=60, gap_y=250, gap_size=150)
    assert pipe.x == 200.0
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test that Pipe.move correctly updates x position."""
    pipe = Pipe(x=200.0, width=60, gap_y=250, gap_size=150)
    dx = 3.0
    pipe.move(dx)
    assert pipe.x == 200.0 - dx


def test_pipe_gap_bounds():
    """Test that Pipe.gap_bounds returns correct gap boundaries."""
    pipe = Pipe(x=200.0, width=60, gap_y=250, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250 - 150 / 2
    assert gap_bottom == 250 + 150 / 2


def test_pipe_body_regions():
    """Test that Pipe.body_regions returns correct body rectangles."""
    pipe = Pipe(x=200.0, width=60, gap_y=250, gap_size=150)
    world_height = 600
    upper_rect, lower_rect = pipe.body_regions(world_height)
    # Upper pipe region (from top to gap_top)
    assert upper_rect[0] == 200.0  # left
    assert upper_rect[1] == 0.0    # top
    assert upper_rect[2] == 260.0  # right
    assert upper_rect[3] == 175.0  # bottom (gap_y - gap_size/2)
    # Lower pipe region (from gap_bottom to bottom)
    assert lower_rect[0] == 200.0  # left
    assert lower_rect[1] == 425.0  # top (gap_y + gap_size/2)
    assert lower_rect[2] == 260.0  # right
    assert lower_rect[3] == 600.0  # bottom


def test_game_initialization():
    """Test that Game initializes with correct default values."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 3.0
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is True
    assert isinstance(game.bird, Bird)
    assert len(game.pipes) == 0


def test_game_add_pipe():
    """Test that Game.add_pipe adds pipes correctly."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    pipe = game.add_pipe(x=200, width=60, gap_y=250, gap_size=150)
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 200
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_without_pipes():
    """Test that Game.step works correctly without pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.bird.y = 300.0
    initial_y = game.bird.y
    initial_velocity = game.bird.vy
    game.step()
    assert game.bird.y == initial_y + initial_velocity + game.gravity
    assert game.state == 'running'


def test_game_step_with_pipe_collision():
    """Test that Game.step detects bird-pipe collision."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    # Place bird at a position where it collides with a pipe
    game.bird.x = 200.0
    game.bird.y = 300.0
    pipe = game.add_pipe(x=200, width=60, gap_y=250, gap_size=150)
    # Move pipe so it's at bird position
    pipe.x = 200.0
    game.step()
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_step_scoring():
    """Test that Game.step handles scoring correctly."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    pipe = game.add_pipe(x=200, width=60, gap_y=250, gap_size=150)
    # Position bird to pass the pipe
    game.bird.x = 260.0  # Just after the pipe
    game.bird.y = 300.0
    game.step()
    assert game.score == 1
    assert pipe.scored is True


def test_game_flap():
    """Test that Game.flap correctly calls Bird.flap()."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    initial_velocity = game.bird.vy
    game.flap()
    assert game.bird.vy == initial_velocity - game.bird.flap_impulse


def test_game_reset():
    """Test that Game.reset restores initial conditions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    # Add a pipe and score
    pipe = game.add_pipe(x=200, width=60, gap_y=250, gap_size=150)
    game.bird.x = 260.0
    game.bird.y = 300.0
    game.step()
    game.reset()
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.bird.x == 100.0
    assert game.bird.y == 300.0
    assert game.bird.vy == 0.0
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_game_get_state():
    """Test that Game.get_state returns correct state dictionary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    state = game.get_state()
    expected_keys = ['score', 'state']
    for key in expected_keys:
        assert key in state
    assert state['score'] == 0
    assert state['state'] == 'running'