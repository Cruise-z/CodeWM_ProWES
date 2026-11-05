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
    """Test that Bird flap applies the correct impulse."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Initial state
    assert bird.vy == 0.0
    
    # Apply flap
    bird.flap()
    
    # Should have negative velocity (upward)
    assert bird.vy == -8.0


def test_bird_gravity():
    """Test that Bird applies gravity correctly."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Apply gravity
    bird.apply_gravity(0.5)
    
    # Velocity should increase
    assert bird.vy == 0.5


def test_bird_update_position():
    """Test that Bird updates position correctly based on velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    bird.vy = 5.0
    
    # Update position
    bird.update_position()
    
    # Position should change according to velocity
    assert bird.y == 305.0


def test_bird_bounds():
    """Test that Bird bounds calculation is correct."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    left, top, right, bottom = bird.bounds()
    
    assert left == 100.0
    assert top == 300.0
    assert right == 130.0
    assert bottom == 330.0


def test_bird_reset():
    """Test that Bird reset restores initial state."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    bird.vy = 5.0
    bird.alive = False
    bird.collided = True
    
    # Reset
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
    """Test that Pipe moves horizontally correctly."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    # Move pipe
    pipe.move(-3.0)
    
    assert pipe.x == 297.0


def test_pipe_gap_bounds():
    """Test that Pipe gap bounds are calculated correctly."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 250.0
    assert gap_bottom == 400.0


def test_pipe_body_regions():
    """Test that Pipe body regions are calculated correctly."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(600)
    
    # Upper pipe region (from top to gap_top)
    assert upper_rect[0] == 300.0  # left
    assert upper_rect[1] == 0.0    # top
    assert upper_rect[2] == 360.0  # right
    assert upper_rect[3] == 250.0  # bottom
    
    # Lower pipe region (from gap_bottom to bottom)
    assert lower_rect[0] == 300.0  # left
    assert lower_rect[1] == 400.0  # top
    assert lower_rect[2] == 360.0  # right
    assert lower_rect[3] == 600.0  # bottom


def test_game_initialization():
    """Test that Game initializes with correct default values."""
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
    assert game.end_when_no_pipes is True


def test_game_add_pipe():
    """Test that Game can add a pipe."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_without_collision():
    """Test Game step when no collisions occur."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Initial state
    initial_state = game.get_state()
    assert initial_state['state'] == 'running'
    assert initial_state['score'] == 0
    
    # Step forward
    game.step()
    
    # Bird should fall due to gravity
    assert game.bird.vy > 0
    assert game.bird.y > 300  # Initial y position
    
    # Pipe should have moved
    assert game.pipes[0].x < 300  # Moved left


def test_game_flap():
    """Test Game flap function."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Initial velocity
    assert game.bird.vy == 0.0
    
    # Flap
    game.flap()
    
    # Velocity should be negative
    assert game.bird.vy == -8.0


def test_game_reset():
    """Test Game reset functionality."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add a pipe and move bird
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    game.bird.y = 500.0
    game.bird.vy = 5.0
    game.score = 10
    
    # Reset
    game.reset()
    
    # State should be reset
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.bird.x == 100.0
    assert game.bird.y == 300.0
    assert game.bird.vy == 0.0
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_game_get_state():
    """Test Game get_state returns correct dictionary."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    state = game.get_state()
    
    expected_keys = ['score', 'state']
    for key in expected_keys:
        assert key in state
    
    assert state['score'] == 0
    assert state['state'] == 'running'


def test_game_scoring():
    """Test that game scores correctly when bird passes a pipe."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add a pipe that bird can pass
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Position bird so it's just before pipe
    game.bird.x = 290
    game.bird.y = 300
    
    # Step until bird passes the pipe
    for _ in range(20):
        game.step()
        if game.bird.x < 360:  # After passing the pipe
            break
    
    # Verify scoring occurred
    assert game.score == 1
    assert pipe.scored is True


def test_game_game_over_collision():
    """Test that game goes into game_over state when colliding with pipe."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add a pipe that will cause collision
    game.add_pipe(x=120, width=60, gap_y=250, gap_size=150)
    
    # Position bird so it collides
    game.bird.x = 120
    game.bird.y = 300
    game.bird.vy = 0.0  # Stop falling
    
    # Step to trigger collision
    game.step()
    
    # Game should be over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_game_over_boundary():
    """Test that game goes into game_over state when bird hits ground."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Position bird at ground level
    game.bird.y = 570  # Near bottom of screen
    game.bird.vy = 0.0  # Stop falling
    
    # Step to trigger boundary collision
    game.step()
    
    # Game should be over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_completion():
    """Test that game completes when configured and no active pipes."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=3.0
    )
    
    # Add a pipe that gets moved off screen
    game.add_pipe(x=-100, width=60, gap_y=250, gap_size=150)
    
    # Make sure the pipe becomes inactive
    for _ in range(20):
        game.step()
        if not game.pipes[0].active:
            break
    
    # Game should be in completed state
    assert game.state == 'completed'