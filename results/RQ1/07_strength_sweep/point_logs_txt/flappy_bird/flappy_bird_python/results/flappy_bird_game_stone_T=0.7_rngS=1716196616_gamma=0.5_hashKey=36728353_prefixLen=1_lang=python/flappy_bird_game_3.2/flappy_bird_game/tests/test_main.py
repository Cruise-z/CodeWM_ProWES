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
    """Test that flap applies the correct impulse to bird velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    initial_velocity = bird.vy
    bird.flap()
    assert bird.vy == initial_velocity - bird.flap_impulse


def test_bird_apply_gravity():
    """Test that gravity is correctly applied to bird velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    initial_velocity = bird.vy
    gravity = 0.5
    bird.apply_gravity(gravity)
    assert bird.vy == initial_velocity + gravity


def test_bird_update_position():
    """Test that bird position updates correctly based on velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    initial_x, initial_y = bird.x, bird.y
    bird.vy = 5.0
    bird.update_position()
    assert bird.x == initial_x
    assert bird.y == initial_y + 5.0


def test_bird_bounds():
    """Test that bird bounds calculation is correct."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    left, top, right, bottom = bird.bounds()
    assert left == 100.0
    assert top == 300.0
    assert right == 130.0
    assert bottom == 330.0


def test_bird_reset():
    """Test that bird reset restores initial conditions."""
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
    """Test that pipe moves horizontally by specified distance."""
    pipe = Pipe(x=200.0, width=60, gap_y=250, gap_size=150)
    initial_x = pipe.x
    dx = 3.0
    pipe.move(dx)
    assert pipe.x == initial_x - dx


def test_pipe_gap_bounds():
    """Test that gap bounds are calculated correctly."""
    pipe = Pipe(x=200.0, width=60, gap_y=250, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250 - 150 / 2
    assert gap_bottom == 250 + 150 / 2


def test_pipe_body_regions():
    """Test that pipe body regions are calculated correctly."""
    pipe = Pipe(x=200.0, width=60, gap_y=250, gap_size=150)
    world_height = 600
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper pipe region
    assert upper_rect[0] == 200.0  # left
    assert upper_rect[1] == 0.0    # top
    assert upper_rect[2] == 260.0  # right
    assert upper_rect[3] == 175.0  # bottom (gap_y - gap_size/2)
    
    # Lower pipe region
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
    """Test that pipes are added correctly to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    pipe = game.add_pipe(x=200, width=60, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 200
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_without_pipes():
    """Test stepping through game without any pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial state
    initial_state = game.get_state()
    assert initial_state['state'] == 'running'
    assert initial_state['score'] == 0
    
    # Step the game
    game.step()
    
    # State should remain running
    state = game.get_state()
    assert state['state'] == 'running'
    assert state['score'] == 0
    assert game.bird.y > 300.0  # Bird should fall due to gravity


def test_game_step_with_pipe_collision():
    """Test game over when bird collides with a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe that will cause collision
    game.add_pipe(x=100, width=60, gap_y=300, gap_size=150)
    
    # Position bird to collide with pipe
    game.bird.x = 120
    game.bird.y = 300
    
    # Step until collision
    while game.state == 'running':
        game.step()
    
    # Game should be over
    state = game.get_state()
    assert state['state'] == 'game_over'
    assert game.bird.collided is True


def test_game_step_with_boundary_collision():
    """Test game over when bird hits the top or bottom boundary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Position bird at the bottom boundary
    game.bird.y = 600
    game.bird.vy = 0.0
    
    # Step until collision
    while game.state == 'running':
        game.step()
    
    # Game should be over
    state = game.get_state()
    assert state['state'] == 'game_over'
    assert game.bird.collided is True


def test_game_scoring():
    """Test scoring when bird passes through a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=100, width=60, gap_y=300, gap_size=150)
    
    # Position bird to pass the pipe
    game.bird.x = 150  # After passing the pipe
    game.bird.y = 300  # Within the gap
    
    # Step through the game
    for _ in range(20):
        game.step()
        if game.state != 'running':
            break
    
    # Score should be 1
    state = game.get_state()
    assert state['score'] == 1
    assert pipe.scored is True


def test_game_reset():
    """Test that game reset restores initial conditions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and score
    game.add_pipe(x=100, width=60, gap_y=300, gap_size=150)
    game.bird.x = 150
    game.bird.y = 300
    game.step()  # This should score
    
    # Verify game has changed
    assert game.score == 1
    assert len(game.pipes) == 1
    
    # Reset game
    game.reset()
    
    # Verify reset worked
    assert game.score == 0
    assert len(game.pipes) == 0
    assert game.state == 'running'
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.bird.x == 100.0  # Default bird position
    assert game.bird.y == 300.0  # Default bird position
    assert game.bird.vy == 0.0   # Default bird velocity