"""
Test suite for the Flappy Bird game implementation.
This module tests the deterministic, step-based API of the game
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
    """Test Bird initialization and basic properties."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    assert bird.x == 100.0
    assert bird.y == 300.0
    assert bird.width == 30
    assert bird.height == 30
    assert bird.alive is True
    assert bird.collided is False
    assert bird.vy == 0.0


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    initial_velocity = bird.vy
    
    bird.flap()
    
    # Velocity should change due to flap impulse
    assert bird.vy != initial_velocity
    assert bird.vy < 0  # Flap should give upward velocity


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    initial_velocity = bird.vy
    
    bird.apply_gravity(0.5)
    
    # Velocity should increase (negative values get less negative)
    assert bird.vy > initial_velocity


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    initial_y = bird.y
    bird.vy = 5.0
    
    bird.update_position()
    
    # Y position should increase due to positive velocity
    assert bird.y == initial_y + bird.vy


def test_bird_bounds():
    """Test Bird boundary calculation."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    left, top, right, bottom = bird.bounds()
    
    assert left == 100.0
    assert top == 300.0
    assert right == 130.0
    assert bottom == 330.0


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    bird.vy = 5.0
    bird.alive = False
    
    bird.reset(x=200.0, y=400.0)
    
    assert bird.x == 200.0
    assert bird.y == 400.0
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe initialization and properties."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    assert pipe.x == 300.0
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    initial_x = pipe.x
    
    pipe.move(-3.0)
    
    assert pipe.x == initial_x - 3.0


def test_pipe_gap_bounds():
    """Test Pipe gap boundary calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 250 - 150 / 2  # 175
    assert gap_bottom == 250 + 150 / 2  # 325


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=250, gap_size=150)
    world_height = 600
    
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper pipe region: from top to gap_top
    expected_upper = (300.0, 0.0, 360.0, 175.0)
    assert upper_rect == expected_upper
    
    # Lower pipe region: from gap_bottom to bottom
    expected_lower = (300.0, 325.0, 360.0, 600.0)
    assert lower_rect == expected_lower


def test_collision_rects_intersect():
    """Test rectangle intersection logic."""
    # Non-intersecting rectangles
    rect1 = (0, 0, 10, 10)
    rect2 = (15, 15, 25, 25)
    assert rects_intersect(rect1, rect2) is False
    
    # Intersecting rectangles
    rect1 = (0, 0, 10, 10)
    rect2 = (5, 5, 15, 15)
    assert rects_intersect(rect1, rect2) is True
    
    # Touching edges
    rect1 = (0, 0, 10, 10)
    rect2 = (10, 0, 20, 10)
    assert rects_intersect(rect1, rect2) is False


def test_collision_bird_hits_boundary():
    """Test boundary collision detection."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    
    # Within boundaries - should not collide
    assert bird_hits_boundary(bird, 600) is False
    
    # Hit top boundary
    bird.y = 0
    assert bird_hits_boundary(bird, 600) is True
    
    # Hit bottom boundary
    bird.y = 600
    assert bird_hits_boundary(bird, 600) is True


def test_collision_bird_hits_pipe():
    """Test pipe collision detection."""
    bird = Bird(x=100.0, y=300.0, width=30, height=30)
    pipe = Pipe(x=90.0, width=60, gap_y=250, gap_size=150)
    
    # Bird should hit pipe body since it's overlapping
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Move bird away from pipe - should not collide
    bird.x = 200.0
    bird.y = 300.0
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_initialization():
    """Test Game initialization and basic properties."""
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
    """Test adding pipes to the game."""
    game = Game(400, 600, 0.5, 3.0)
    
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_basic():
    """Test basic game stepping functionality."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Initial state
    initial_state = game.get_state()
    assert initial_state['state'] == 'running'
    assert initial_state['score'] == 0
    
    # Step the game
    game.step()
    
    # Bird should have moved down due to gravity
    assert game.bird.y > 300.0  # Initial Y was 300
    assert game.bird.vy > 0  # Should be falling
    
    # Pipe should have moved left
    assert game.pipes[0].x < 300.0  # Initial X was 300


def test_game_flap():
    """Test flap functionality in game context."""
    game = Game(400, 600, 0.5, 3.0)
    
    initial_velocity = game.bird.vy
    initial_y = game.bird.y
    
    game.flap()
    
    # Velocity should change due to flap
    assert game.bird.vy != initial_velocity
    assert game.bird.vy < 0  # Should be upward
    
    # Position should change slightly after step
    game.step()
    assert game.bird.y < initial_y  # Should be going up


def test_game_scoring():
    """Test scoring when bird passes pipes."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe at x=300
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    # Move bird past pipe (to the right side of the pipe)
    game.bird.x = 360  # Just after the pipe width
    
    # Step to trigger scoring logic
    game.step()
    
    # Score should be 1
    assert game.score == 1
    assert game.pipes[0].scored is True


def test_game_collision_detection():
    """Test collision detection in game."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe that the bird will hit
    game.add_pipe(x=300, width=60, gap_y=300, gap_size=150)
    
    # Position bird to hit pipe body
    game.bird.x = 300
    game.bird.y = 300
    
    # Step to trigger collision
    game.step()
    
    # Game should be over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(400, 600, 0.5, 3.0)
    
    # Add a pipe and score
    game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    game.bird.x = 360  # Trigger scoring
    game.step()
    
    # Verify game has changed
    assert game.score == 1
    assert game.state == 'running'
    
    # Reset game
    game.reset()
    
    # State should be reset
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.bird.x == 100.0  # Default bird position
    assert game.bird.y == 300.0  # Default bird position


def test_game_completion():
    """Test game completion when no pipes remain."""
    game = Game(400, 600, 0.5, 3.0)
    game.end_when_no_pipes = True
    
    # Add a pipe and move it off screen
    game.add_pipe(x=-100, width=60, gap_y=250, gap_size=150)
    
    # Step enough times to make pipe inactive
    for _ in range(20):
        game.step()
    
    # Game should be in completed state
    assert game.state == 'completed'