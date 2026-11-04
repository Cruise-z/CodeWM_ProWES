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
    assert bird.vy == 0.0
    assert bird.width == 30
    assert bird.height == 30
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test that Bird.flap() applies the correct impulse."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    initial_velocity = bird.vy
    bird.flap()
    assert bird.vy == initial_velocity - bird.flap_impulse


def test_bird_apply_gravity():
    """Test that Bird.apply_gravity() adds gravity to velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    initial_velocity = bird.vy
    gravity = 0.5
    bird.apply_gravity(gravity)
    assert bird.vy == initial_velocity + gravity


def test_bird_update_position():
    """Test that Bird.update_position() updates position based on velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    initial_x, initial_y = bird.x, bird.y
    bird.vy = 5.0
    bird.update_position()
    assert bird.x == initial_x
    assert bird.y == initial_y + 5.0


def test_bird_bounds():
    """Test that Bird.bounds() returns correct boundary coordinates."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    left, top, right, bottom = bird.bounds()
    assert left == 100.0
    assert top == 300.0
    assert right == 130.0
    assert bottom == 330.0


def test_bird_reset():
    """Test that Bird.reset() restores initial position."""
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
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    assert pipe.x == 300.0
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test that Pipe.move() updates x coordinate correctly."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    dx = 3.0
    pipe.move(dx)
    assert pipe.x == 300.0 - dx


def test_pipe_gap_bounds():
    """Test that Pipe.gap_bounds() returns correct gap boundaries."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250 - 150 / 2
    assert gap_bottom == 250 + 150 / 2


def test_pipe_body_regions():
    """Test that Pipe.body_regions() returns correct pipe body rectangles."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    world_height = 600
    upper_rect, lower_rect = pipe.body_regions(world_height)
    expected_upper_bottom = 250 - 150 / 2
    expected_lower_top = 250 + 150 / 2
    assert upper_rect == (300.0, 0.0, 360.0, expected_upper_bottom)
    assert lower_rect == (300.0, expected_lower_top, 360.0, world_height)


def test_game_initialization():
    """Test that Game initializes with correct default values."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 3.0
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test that Game.add_pipe() adds pipes correctly."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_without_collision():
    """Test that Game.step() works correctly without collisions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Initial state
    initial_bird_y = game.bird.y
    initial_score = game.score
    initial_pipe_x = game.pipes[0].x
    
    # Step the game
    game.step()
    
    # Verify bird falls due to gravity
    assert game.bird.y > initial_bird_y
    assert game.bird.vy > 0.0
    # Verify pipe moves left
    assert game.pipes[0].x < initial_pipe_x
    # Verify no score increase
    assert game.score == initial_score
    # Verify game continues running
    assert game.state == 'running'


def test_game_flap():
    """Test that Game.flap() applies flap to bird."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    initial_velocity = game.bird.vy
    game.flap()
    assert game.bird.vy == initial_velocity - game.bird.flap_impulse


def test_game_boundary_collision():
    """Test that Game detects bird boundary collisions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Position bird at the bottom boundary
    game.bird.y = game.world_height - game.bird.height
    
    # Step to trigger collision
    game.step()
    
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_pipe_collision():
    """Test that Game detects bird pipe collisions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Place a pipe directly in front of the bird
    pipe = game.add_pipe(x=game.bird.x + game.bird.width, width=60, gap_y=300, gap_size=150)
    
    # Position bird to collide with pipe
    game.bird.y = 250  # Just below the gap
    
    # Step to trigger collision
    game.step()
    
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_scoring():
    """Test that Game correctly handles scoring when passing pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe that the bird will pass
    pipe = game.add_pipe(x=game.bird.x + game.bird.width + 10, width=60, gap_y=300, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = pipe.x + pipe.width + 1
    
    # Step to trigger scoring
    game.step()
    
    assert game.score == 1
    assert pipe.scored is True


def test_game_reset():
    """Test that Game.reset() restores initial conditions."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and score
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    game.bird.x = 350  # Pass the pipe
    game.step()  # Trigger scoring
    
    # Reset game
    game.reset()
    
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.bird.x == 100.0  # Default bird position
    assert game.bird.y == 300.0  # Default bird position


def test_game_completion():
    """Test that Game completes when configured and no active pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.end_when_no_pipes = True
    
    # Add a pipe and move it off screen
    game.add_pipe(x=-100, width=60, gap_y=250, gap_size=150)
    
    # Step until pipe is no longer active
    while game.pipes[0].active:
        game.step()
    
    # Now there are no active pipes
    game.step()
    
    assert game.state == 'completed'