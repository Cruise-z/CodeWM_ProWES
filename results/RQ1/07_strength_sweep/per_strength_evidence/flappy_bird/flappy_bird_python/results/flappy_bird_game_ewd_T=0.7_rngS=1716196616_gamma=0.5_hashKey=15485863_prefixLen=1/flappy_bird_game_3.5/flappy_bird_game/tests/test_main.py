"""
Automated test suite for the Flappy Bird game implementation.
Tests cover core game mechanics including initialization, physics,
movement, collision detection, scoring, and state management.
All tests are deterministic and use the step-based API.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


def test_bird_initialization():
    """Test Bird object initialization with correct default values."""
    bird = Bird(x=100, y=300, width=30, height=20)
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False
    assert bird.flap_impulse == -8.0


def test_bird_flap():
    """Test that flap correctly applies impulse to bird's velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    bird.flap()
    assert bird.vy == initial_velocity + bird.flap_impulse


def test_bird_apply_gravity():
    """Test that gravity correctly increases bird's downward velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    gravity = 0.5
    bird.apply_gravity(gravity)
    assert bird.vy == initial_velocity + gravity


def test_bird_update_position():
    """Test that bird's position updates correctly based on velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_x, initial_y = bird.x, bird.y
    initial_velocity = bird.vy
    bird.update_position()
    assert bird.x == initial_x
    assert bird.y == initial_y + initial_velocity


def test_bird_bounds():
    """Test that bird bounds calculation is correct."""
    bird = Bird(x=100, y=300, width=30, height=20)
    left, top, right, bottom = bird.bounds()
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 320


def test_bird_reset():
    """Test that bird reset restores initial state."""
    bird = Bird(x=100, y=300, width=30, height=20)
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
    """Test Pipe object initialization with correct default values."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test that pipe moves horizontally by specified distance."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    initial_x = pipe.x
    dx = -2.0
    pipe.move(dx)
    assert pipe.x == initial_x + dx


def test_pipe_gap_bounds():
    """Test that gap bounds calculation is correct."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 200 - 150 / 2
    assert gap_bottom == 200 + 150 / 2


def test_pipe_body_regions():
    """Test that pipe body regions are calculated correctly."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    world_height = 600
    upper_rect, lower_rect = pipe.body_regions(world_height)
    # Upper pipe region (from top to gap_top)
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0   # top
    assert upper_rect[2] == 350  # right
    assert upper_rect[3] == 125  # bottom (200 - 150/2)
    # Lower pipe region (from gap_bottom to bottom)
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == 375  # top (200 + 150/2)
    assert lower_rect[2] == 350  # right
    assert lower_rect[3] == 600  # bottom


def test_game_initialization():
    """Test Game object initialization with correct default values."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 2.0
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.width == 30
    assert game.bird.height == 20
    assert game.pipes == []
    assert game.score == 0
    assert game.state == "running"
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding a pipe to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    pipe = game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_flap():
    """Test that flap calls bird.flap()."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    initial_velocity = game.bird.vy
    game.flap()
    assert game.bird.vy == initial_velocity + game.bird.flap_impulse


def test_game_step_without_pipes():
    """Test stepping game without any pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    initial_bird_y = game.bird.y
    initial_bird_velocity = game.bird.vy
    game.step()
    assert game.bird.y == initial_bird_y + initial_bird_velocity
    assert game.bird.vy == initial_bird_velocity + game.gravity
    assert game.score == 0
    assert game.state == "running"


def test_game_step_with_single_pipe():
    """Test stepping game with a single pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    pipe = game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    initial_bird_y = game.bird.y
    initial_bird_velocity = game.bird.vy
    initial_pipe_x = pipe.x
    game.step()
    assert game.bird.y == initial_bird_y + initial_bird_velocity
    assert game.bird.vy == initial_bird_velocity + game.gravity
    assert pipe.x == initial_pipe_x - game.pipe_speed
    assert game.score == 0
    assert game.state == "running"


def test_game_boundary_collision():
    """Test that game detects boundary collision correctly."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    # Move bird below the bottom boundary
    game.bird.y = 620
    game.bird.vy = 0
    game.step()
    assert game.state == "game_over"
    assert game.bird.collided is True


def test_game_pipe_collision():
    """Test that game detects pipe collision correctly."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    pipe = game.add_pipe(x=100, width=50, gap_y=300, gap_size=150)
    # Position bird to collide with pipe
    game.bird.x = 110
    game.bird.y = 290
    game.step()
    assert game.state == "game_over"
    assert game.bird.collided is True


def test_game_scoring():
    """Test that game scores correctly when bird passes a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    pipe = game.add_pipe(x=100, width=50, gap_y=300, gap_size=150)
    # Move bird past the pipe
    game.bird.x = 160
    game.bird.y = 300
    game.step()
    assert game.score == 1
    assert pipe.scored is True


def test_game_reset():
    """Test that game reset restores initial state."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    game.bird.x = 200
    game.bird.y = 400
    game.bird.vy = 5.0
    game.score = 10
    game.state = "game_over"
    game.reset()
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.pipes == []
    assert game.score == 0
    assert game.state == "running"


def test_game_get_state():
    """Test that get_state returns correct dictionary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    state = game.get_state()
    assert "bird" in state
    assert "pipes" in state
    assert "score" in state
    assert "state" in state
    assert state["score"] == 0
    assert state["state"] == "running"
    assert len(state["pipes"]) == 1
    assert state["bird"]["x"] == 100
    assert state["bird"]["y"] == 300
    assert state["bird"]["vy"] == 0
    assert state["bird"]["alive"] is True
    assert state["bird"]["collided"] is False