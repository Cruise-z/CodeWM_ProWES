"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


def test_bird_initialization():
    """Test Bird initialization and basic properties."""
    bird = Bird(x=100, y=300, width=30, height=30)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.width == 30
    assert bird.height == 30
    assert bird.alive is True
    assert bird.collided is False
    assert bird.flap_impulse == -8.0


def test_bird_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=30)
    gravity = 0.5
    
    # Apply gravity multiple times
    bird.apply_gravity(gravity)
    assert bird.vy == gravity
    
    bird.apply_gravity(gravity)
    assert bird.vy == 2 * gravity


def test_bird_flap():
    """Test Bird flap impulse."""
    bird = Bird(x=100, y=300, width=30, height=30)
    
    # Initial velocity should be 0
    assert bird.vy == 0.0
    
    # Flap should set velocity to negative impulse
    bird.flap()
    assert bird.vy == bird.flap_impulse


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100, y=300, width=30, height=30)
    
    # Set initial velocity
    bird.vy = 5.0
    
    # Update position
    bird.update_position()
    assert bird.y == 305.0  # y = 300 + 5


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
    
    # Change some properties
    bird.vy = 5.0
    bird.alive = False
    
    # Reset
    bird.reset(x=200, y=400)
    
    assert bird.x == 200
    assert bird.y == 400
    assert bird.vy == 0.0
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
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Move pipe left by 3 units
    pipe.move(-3)
    assert pipe.x == 297


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 200 - 150 / 2  # 125
    assert gap_bottom == 200 + 150 / 2  # 275


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    world_height = 600
    
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper pipe region (from top to gap_top)
    expected_upper = (300, 0, 360, 125)
    assert upper_rect == expected_upper
    
    # Lower pipe region (from gap_bottom to bottom)
    expected_lower = (300, 275, 360, 600)
    assert lower_rect == expected_lower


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
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding a pipe to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    pipe = game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_step_without_pipes():
    """Test stepping the game without any pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial state
    state = game.get_state()
    assert state['state'] == 'running'
    assert state['score'] == 0
    
    # Step the game
    game.step()
    
    # State should remain running
    state = game.get_state()
    assert state['state'] == 'running'
    assert state['score'] == 0


def test_game_step_with_pipe():
    """Test stepping the game with a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Initial state
    state = game.get_state()
    assert state['state'] == 'running'
    assert state['score'] == 0
    
    # Step the game
    game.step()
    
    # Pipe should have moved
    assert game.pipes[0].x == 297  # 300 - 3
    
    # State should still be running
    state = game.get_state()
    assert state['state'] == 'running'
    assert state['score'] == 0


def test_game_flap():
    """Test bird flap action."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial bird velocity
    assert game.bird.vy == 0.0
    
    # Flap
    game.flap()
    
    # Bird velocity should change
    assert game.bird.vy == -8.0  # flap_impulse


def test_game_collision_with_boundaries():
    """Test collision detection with world boundaries."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Move bird to top boundary
    game.bird.y = 0
    game.bird.vy = -1.0  # Moving up
    
    # Step should cause collision
    game.step()
    
    assert game.bird.collided is True
    assert game.state == 'game_over'


def test_game_collision_with_pipe():
    """Test collision detection with pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=100, width=60, gap_y=300, gap_size=150)
    
    # Position bird to collide with pipe
    game.bird.x = 120  # Inside pipe x range
    game.bird.y = 250  # Inside pipe gap vertically
    
    # Step should cause collision
    game.step()
    
    assert game.bird.collided is True
    assert game.state == 'game_over'


def test_game_scoring():
    """Test scoring when bird passes a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=100, width=60, gap_y=300, gap_size=150)
    
    # Position bird to pass pipe
    game.bird.x = 150  # Past pipe x position
    
    # Step should score
    game.step()
    
    assert game.score == 1
    assert pipe.scored is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and score
    game.add_pipe(x=100, width=60, gap_y=300, gap_size=150)
    game.bird.x = 150
    game.step()
    
    # Verify state before reset
    assert game.score == 1
    assert len(game.pipes) == 1
    
    # Reset game
    game.reset()
    
    # Verify state after reset
    assert game.score == 0
    assert len(game.pipes) == 0
    assert game.state == 'running'
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.bird.x == 50  # Default starting position
    assert game.bird.y == 300  # Default starting position


def test_game_completion():
    """Test game completion when no pipes remain."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.end_when_no_pipes = True
    
    # Add a pipe and score
    pipe = game.add_pipe(x=100, width=60, gap_y=300, gap_size=150)
    game.bird.x = 150
    game.step()
    
    # Remove pipe
    game.pipes.clear()
    
    # Step should trigger completion
    game.step()
    
    assert game.state == 'completed'