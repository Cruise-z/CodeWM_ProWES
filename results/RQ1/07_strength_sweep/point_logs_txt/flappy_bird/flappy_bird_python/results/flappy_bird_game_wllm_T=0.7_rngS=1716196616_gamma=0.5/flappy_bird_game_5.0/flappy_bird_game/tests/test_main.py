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
    """Test Bird initialization and basic properties."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False
    assert bird.vy == 0.0


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Initial state
    assert bird.vy == 0.0
    
    # Flap should apply upward impulse
    bird.flap()
    assert bird.vy == -8.0  # Default flap_impulse


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Apply gravity
    bird.apply_gravity(0.5)
    assert bird.vy == 0.5
    
    # Apply gravity again
    bird.apply_gravity(0.5)
    assert bird.vy == 1.0


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Set velocity
    bird.vy = 5.0
    
    # Update position
    bird.update_position()
    assert bird.y == 305.0  # 300 + 5


def test_bird_bounds():
    """Test Bird bounds calculation."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    left, top, right, bottom = bird.bounds()
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 320


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Change state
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
    """Test Pipe initialization and basic properties."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Move pipe
    pipe.move(-2.0)
    assert pipe.x == 298.0


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 125  # gap_y - gap_size/2 = 250 - 75
    assert gap_bottom == 375  # gap_y + gap_size/2 = 250 + 75


def test_pipe_body_regions():
    """Test Pipe body regions calculation."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(world_height=600)
    
    # Upper pipe region
    assert upper_rect[0] == 300      # x
    assert upper_rect[1] == 0        # y (top of screen)
    assert upper_rect[2] == 50       # width
    assert upper_rect[3] == 125      # height (gap_top)
    
    # Lower pipe region
    assert lower_rect[0] == 300      # x
    assert lower_rect[1] == 375      # y (gap_bottom)
    assert lower_rect[2] == 50       # width
    assert lower_rect[3] == 225      # height (world_height - gap_bottom)


def test_collision_rects_intersect():
    """Test rectangle intersection function."""
    # Rectangles that intersect
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 10, 10)
    assert rects_intersect(rect_a, rect_b) is True
    
    # Rectangles that don't intersect
    rect_a = (0, 0, 5, 5)
    rect_b = (10, 10, 5, 5)
    assert rects_intersect(rect_a, rect_b) is False
    
    # Rectangles that share edges
    rect_a = (0, 0, 10, 10)
    rect_b = (10, 0, 10, 10)
    assert rects_intersect(rect_a, rect_b) is False


def test_collision_bird_hits_boundary():
    """Test Bird boundary collision detection."""
    # Bird above top boundary
    bird = Bird(x=100, y=10, width=30, height=20)
    assert bird_hits_boundary(bird, world_height=600) is True
    
    # Bird below bottom boundary
    bird = Bird(x=100, y=590, width=30, height=20)
    assert bird_hits_boundary(bird, world_height=600) is True
    
    # Bird within boundaries
    bird = Bird(x=100, y=300, width=30, height=20)
    assert bird_hits_boundary(bird, world_height=600) is False


def test_collision_bird_hits_pipe():
    """Test Bird-pipe collision detection."""
    # Create a pipe
    pipe = Pipe(x=100, width=50, gap_y=300, gap_size=150)
    
    # Bird collides with upper pipe
    bird = Bird(x=120, y=100, width=30, height=20)
    assert bird_hits_pipe(bird, pipe, world_height=600) is True
    
    # Bird collides with lower pipe
    bird = Bird(x=120, y=500, width=30, height=20)
    assert bird_hits_pipe(bird, pipe, world_height=600) is True
    
    # Bird passes through gap
    bird = Bird(x=120, y=300, width=30, height=20)
    assert bird_hits_pipe(bird, pipe, world_height=600) is False
    
    # Bird just outside pipe horizontally
    bird = Bird(x=50, y=300, width=30, height=20)
    assert bird_hits_pipe(bird, pipe, world_height=600) is False


def test_game_initialization():
    """Test Game initialization."""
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
    assert game.state == "running"
    assert game.end_when_no_pipes is True


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_without_pipes():
    """Test game step when no pipes exist."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Initially, no pipes exist, but game should still run
    game.step()
    
    # Bird should fall due to gravity
    assert game.bird.y > 300  # Initial y position


def test_game_step_with_pipes():
    """Test game step with pipes present."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Step the game
    game.step()
    
    # Check that pipe has moved
    assert game.pipes[0].x < 300
    
    # Check that bird has fallen due to gravity
    assert game.bird.y > 300


def test_game_flap():
    """Test game flap functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Initially bird should have zero vertical velocity
    assert game.bird.vy == 0.0
    
    # Flap
    game.flap()
    
    # Bird should now have negative vertical velocity
    assert game.bird.vy == -8.0


def test_game_scoring():
    """Test game scoring when bird passes pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    game.add_pipe(x=100, width=50, gap_y=300, gap_size=150)
    
    # Move bird past pipe
    game.bird.x = 125  # Past pipe x=100, width=50
    
    # Step to trigger scoring
    game.step()
    
    # Score should be incremented
    assert game.score == 1


def test_game_collision_detection():
    """Test game collision detection."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    game.add_pipe(x=100, width=50, gap_y=300, gap_size=150)
    
    # Move bird to collide with pipe
    game.bird.x = 120
    game.bird.y = 100  # Above gap
    
    # Step to trigger collision
    game.step()
    
    # Game should be over and bird should be marked as collided
    assert game.state == "game_over"
    assert game.bird.collided is True


def test_game_boundary_collision():
    """Test game boundary collision detection."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Move bird to hit bottom boundary
    game.bird.y = 600
    
    # Step to trigger collision
    game.step()
    
    # Game should be over and bird should be marked as collided
    assert game.state == "game_over"
    assert game.bird.collided is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    game.add_pipe(x=100, width=50, gap_y=300, gap_size=150)
    
    # Make some moves
    game.flap()
    game.step()
    
    # Verify state change
    assert game.score == 0  # No scoring in this scenario
    assert game.state == "running"
    
    # Reset
    game.reset()
    
    # Game should be reset to initial state
    assert game.score == 0
    assert game.state == "running"
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0.0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert len(game.pipes) == 0


def test_game_get_state():
    """Test game state retrieval."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    state = game.get_state()
    
    expected_keys = {"score", "game_over", "bird_x", "bird_y", "bird_velocity", "pipes"}
    assert set(state.keys()) >= expected_keys
    
    # Check some values
    assert state["score"] == 0
    assert state["game_over"] is False
    assert state["bird_x"] == 100
    assert state["bird_y"] == 300
    assert state["bird_velocity"] == 0.0
    assert state["pipes"] == []


def test_deterministic_behavior():
    """Test that the game behaves deterministically."""
    # First run
    game1 = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game1.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Second run with same configuration
    game2 = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game2.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Step both games identically
    for _ in range(5):
        game1.step()
        game2.step()
    
    # Results should be identical
    assert game1.get_state() == game2.get_state()