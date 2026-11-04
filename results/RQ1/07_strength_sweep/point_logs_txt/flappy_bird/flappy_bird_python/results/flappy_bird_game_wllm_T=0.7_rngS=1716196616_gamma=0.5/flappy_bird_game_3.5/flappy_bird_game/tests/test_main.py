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
    
    # Rectangles that share an edge (should not intersect)
    rect_a = (0, 0, 5, 5)
    rect_b = (5, 0, 5, 5)
    assert rects_intersect(rect_a, rect_b) is False


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    # Bird above top boundary
    bird = Bird(x=100, y=10, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird below bottom boundary
    bird = Bird(x=100, y=590, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird within boundaries
    bird = Bird(x=100, y=300, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is False


def test_collision_bird_hits_pipe():
    """Test bird-pipe collision detection."""
    # Create a pipe
    pipe = Pipe(x=100, width=50, gap_y=300, gap_size=150)
    
    # Bird collides with upper pipe
    bird = Bird(x=110, y=100, width=30, height=20)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird collides with lower pipe
    bird = Bird(x=110, y=500, width=30, height=20)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird passes through gap (no collision)
    bird = Bird(x=110, y=300, width=30, height=20)
    assert bird_hits_pipe(bird, pipe, 600) is False
    
    # Bird is outside pipe horizontally (no collision)
    bird = Bird(x=50, y=300, width=30, height=20)
    assert bird_hits_pipe(bird, pipe, 600) is False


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
    assert game.state == "running"
    assert game.end_when_no_pipes is True
    assert game.bird is not None
    assert game.pipes == []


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
    
    # Step without pipes
    game.step()
    
    # Bird should fall due to gravity
    initial_y = 300.0
    assert game.bird.y > initial_y  # Bird should have fallen


def test_game_step_with_pipes():
    """Test game step with pipes present."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Store initial position
    initial_x = game.bird.x
    initial_y = game.bird.y
    
    # Step the game
    game.step()
    
    # Bird should have moved due to gravity
    assert game.bird.y > initial_y
    
    # Pipe should have moved
    assert game.pipes[0].x < 300
    
    # No collision yet
    assert game.state == "running"


def test_game_flap():
    """Test game flap functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Store initial velocity
    initial_vy = game.bird.vy
    
    # Flap
    game.flap()
    
    # Velocity should have changed
    assert game.bird.vy != initial_vy


def test_game_collision_detection():
    """Test game collision detection."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe that will cause collision
    game.add_pipe(x=100, width=50, gap_y=300, gap_size=150)
    
    # Move bird to collide with pipe
    game.bird.x = 110
    game.bird.y = 100
    
    # Step to trigger collision
    game.step()
    
    # Game should be over
    assert game.state == "game_over"
    assert game.bird.collided is True


def test_game_boundary_collision():
    """Test game boundary collision detection."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Move bird to hit bottom boundary
    game.bird.y = 600
    
    # Step to trigger collision
    game.step()
    
    # Game should be over
    assert game.state == "game_over"
    assert game.bird.collided is True


def test_game_scoring():
    """Test game scoring functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    game.add_pipe(x=100, width=50, gap_y=300, gap_size=150)
    
    # Move bird past pipe
    game.bird.x = 125  # Past pipe edge
    
    # Step to trigger scoring
    game.step()
    
    # Score should be incremented
    assert game.score == 1


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    game.add_pipe(x=100, width=50, gap_y=300, gap_size=150)
    
    # Move bird
    game.bird.x = 125
    
    # Step to trigger scoring
    game.step()
    
    # Store initial score
    initial_score = game.score
    
    # Reset
    game.reset()
    
    # Game should be reset to initial state
    assert game.score == 0
    assert game.state == "running"
    assert game.pipes == []
    assert game.bird.x == 100  # Default position
    assert game.bird.y == 300  # Default position
    assert game.bird.vy == 0.0  # Default velocity


def test_game_completion():
    """Test game completion when no active pipes and configured."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Set to not end when no pipes
    game.end_when_no_pipes = False
    
    # Step to trigger completion
    game.step()
    
    # Game should be completed
    assert game.state == "completed"