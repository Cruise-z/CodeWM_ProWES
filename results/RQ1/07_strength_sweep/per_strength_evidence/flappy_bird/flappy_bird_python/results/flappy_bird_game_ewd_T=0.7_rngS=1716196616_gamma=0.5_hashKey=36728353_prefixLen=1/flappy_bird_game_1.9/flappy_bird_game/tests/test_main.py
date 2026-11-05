"""
Test suite for the Flappy Bird game implementation.
This module tests the deterministic, step-based API of the game
using pytest without any GUI or real-time input dependencies.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


def test_bird_initialization():
    """Test Bird initialization and basic properties."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    assert bird.x == 100.0
    assert bird.y == 300.0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    initial_velocity = bird.vy
    
    bird.flap()
    
    # Velocity should change due to flap impulse
    assert bird.vy != initial_velocity
    # Bird should be alive after flapping
    assert bird.alive is True


def test_bird_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    initial_velocity = bird.vy
    
    # Apply gravity
    bird.apply_gravity(0.5)
    
    # Velocity should increase (negative because Y axis points down)
    assert bird.vy > initial_velocity
    assert bird.vy == 0.5


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    initial_x, initial_y = bird.x, bird.y
    initial_velocity = bird.vy
    
    # Update position with current velocity
    bird.update_position()
    
    # Position should change based on velocity
    assert bird.x == initial_x
    assert bird.y == initial_y + initial_velocity
    assert bird.vy == initial_velocity


def test_bird_bounds():
    """Test Bird bounds calculation."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    left, top, right, bottom = bird.bounds()
    
    assert left == 100.0
    assert top == 300.0
    assert right == 130.0
    assert bottom == 320.0


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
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
    """Test Pipe initialization and properties."""
    pipe = Pipe(x=300.0, width=50, gap_y=200, gap_size=150)
    
    assert pipe.x == 300.0
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300.0, width=50, gap_y=200, gap_size=150)
    initial_x = pipe.x
    
    pipe.move(-2.0)
    
    assert pipe.x == initial_x - 2.0


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300.0, width=50, gap_y=200, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 200.0
    assert gap_bottom == 350.0


def test_pipe_body_regions():
    """Test Pipe body region calculations."""
    pipe = Pipe(x=300.0, width=50, gap_y=200, gap_size=150)
    world_height = 600
    
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper pipe region: from top to gap_top
    assert upper_rect[0] == 300.0  # left
    assert upper_rect[1] == 0.0    # top
    assert upper_rect[2] == 350.0  # right
    assert upper_rect[3] == 200.0  # bottom
    
    # Lower pipe region: from gap_bottom to bottom
    assert lower_rect[0] == 300.0  # left
    assert lower_rect[1] == 350.0  # top
    assert lower_rect[2] == 350.0  # right
    assert lower_rect[3] == 600.0  # bottom


def test_collision_bird_boundary():
    """Test bird boundary collision detection."""
    from flappy_bird_game.collision import bird_hits_boundary
    
    # Test collision with bottom boundary
    bird = Bird(x=100.0, y=600.0, width=30, height=20)
    result = bird_hits_boundary(bird, 600)
    assert result is True
    
    # Test no collision with bottom boundary
    bird = Bird(x=100.0, y=500.0, width=30, height=20)
    result = bird_hits_boundary(bird, 600)
    assert result is False
    
    # Test collision with top boundary
    bird = Bird(x=100.0, y=0.0, width=30, height=20)
    result = bird_hits_boundary(bird, 600)
    assert result is True
    
    # Test no collision with top boundary
    bird = Bird(x=100.0, y=10.0, width=30, height=20)
    result = bird_hits_boundary(bird, 600)
    assert result is False


def test_collision_bird_pipe_upper():
    """Test bird collision with upper pipe region."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    bird = Bird(x=320.0, y=190.0, width=30, height=20)
    pipe = Pipe(x=300.0, width=50, gap_y=200, gap_size=150)
    
    result = bird_hits_pipe(bird, pipe, 600)
    assert result is True


def test_collision_bird_pipe_lower():
    """Test bird collision with lower pipe region."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    bird = Bird(x=320.0, y=360.0, width=30, height=20)
    pipe = Pipe(x=300.0, width=50, gap_y=200, gap_size=150)
    
    result = bird_hits_pipe(bird, pipe, 600)
    assert result is True


def test_collision_bird_pipe_no_collision():
    """Test bird not colliding with pipe when not touching."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    bird = Bird(x=320.0, y=300.0, width=30, height=20)
    pipe = Pipe(x=300.0, width=50, gap_y=200, gap_size=150)
    
    result = bird_hits_pipe(bird, pipe, 600)
    assert result is False


def test_collision_rects_intersect():
    """Test rectangle intersection logic."""
    from flappy_bird_game.collision import rects_intersect
    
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


def test_game_initialization():
    """Test Game initialization and basic properties."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 2.0
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is True


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    pipe = game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_step_basic():
    """Test basic game stepping functionality."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Initial state
    initial_state = game.get_state()
    assert initial_state['state'] == 'running'
    assert initial_state['score'] == 0
    
    # Step the game
    game.step()
    
    # State should remain running
    state_after_step = game.get_state()
    assert state_after_step['state'] == 'running'
    assert state_after_step['score'] == 0
    # Bird should have moved due to gravity
    assert game.bird.y > 300.0  # Initial Y position


def test_game_flap():
    """Test flap functionality in the game."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    initial_velocity = game.bird.vy
    
    # Flap the bird
    game.flap()
    
    # Velocity should have changed
    assert game.bird.vy != initial_velocity
    # Bird should still be alive
    assert game.bird.alive is True


def test_game_scoring():
    """Test scoring when bird passes pipes."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe at position 300
    pipe = game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = 340  # Past the right side of the pipe
    game.bird.y = 300  # Within the gap
    
    # Step to trigger scoring
    game.step()
    
    # Score should be 1
    assert game.score == 1
    # Pipe should be marked as scored
    assert pipe.scored is True


def test_game_collision_detection():
    """Test game collision detection."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe that will cause collision
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Position bird to collide with pipe
    game.bird.x = 320
    game.bird.y = 190  # Upper pipe area
    
    # Step to trigger collision
    game.step()
    
    # Game should be over
    assert game.state == 'game_over'
    # Bird should be marked as collided
    assert game.bird.collided is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Set score and advance game
    game.score = 5
    game.bird.x = 500
    game.bird.y = 500
    game.state = 'game_over'
    
    # Reset the game
    game.reset()
    
    # Game should be reset to initial state
    assert game.score == 0
    assert game.state == 'running'
    assert game.bird.x == 100.0  # Default bird position
    assert game.bird.y == 300.0  # Default bird position
    assert game.bird.vy == 0.0   # Default bird velocity
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert len(game.pipes) == 0  # All pipes cleared


def test_game_completion():
    """Test game completion when no active pipes."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    # Add a pipe and move it off screen
    pipe = game.add_pipe(x=-50, width=50, gap_y=200, gap_size=150)
    pipe.active = False  # Mark as inactive
    
    # Step the game
    game.step()
    
    # Game should be completed
    assert game.state == 'completed'