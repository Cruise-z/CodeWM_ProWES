"""
Test suite for the Flappy Bird game implementation.
Tests cover core game mechanics including initialization, physics,
movement, collisions, scoring, and state management.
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
    """Test Bird object initialization and basic properties."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    assert bird.x == 100.0
    assert bird.y == 300.0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False
    assert bird.vy == 0.0


def test_bird_flap():
    """Test Bird flap functionality and velocity change."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    # Initial state
    assert bird.vy == 0.0
    assert bird.alive is True
    
    # Flap should apply positive impulse
    bird.flap()
    assert bird.vy == bird.flap_impulse
    
    # Second flap should override previous velocity
    bird.flap()
    assert bird.vy == bird.flap_impulse


def test_bird_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    # Apply gravity multiple times
    g = 0.5
    bird.apply_gravity(g)
    assert bird.vy == g
    
    bird.apply_gravity(g)
    assert bird.vy == 2 * g


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    # Set initial velocity
    bird.vy = 5.0
    
    # Update position
    bird.update_position()
    assert bird.y == 305.0  # 300 + 5
    
    # Update again
    bird.update_position()
    assert bird.y == 310.0  # 305 + 5


def test_bird_bounds():
    """Test Bird bounding box calculation."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    left, top, right, bottom = bird.bounds()
    assert left == 100.0
    assert top == 300.0
    assert right == 130.0  # 100 + 30
    assert bottom == 320.0  # 300 + 20


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    # Change state
    bird.vy = 10.0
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
    """Test Pipe object initialization."""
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
    
    # Move pipe left by 3 units
    pipe.move(-3.0)
    assert pipe.x == 297.0


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300.0, width=50, gap_y=200, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 200.0  # gap_y
    assert gap_bottom == 350.0  # gap_y + gap_size


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300.0, width=50, gap_y=200, gap_size=150)
    world_height = 600
    
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper pipe rect (from top to gap_top)
    assert upper_rect[0] == 300.0  # x
    assert upper_rect[1] == 0.0    # y (top of screen)
    assert upper_rect[2] == 50.0   # width
    assert upper_rect[3] == 200.0  # height (to gap_y)
    
    # Lower pipe rect (from gap_bottom to bottom)
    assert lower_rect[0] == 300.0  # x
    assert lower_rect[1] == 350.0  # y (from gap_y + gap_size)
    assert lower_rect[2] == 50.0   # width
    assert lower_rect[3] == 250.0  # height (to world_height)


def test_collision_rects_intersect():
    """Test rectangle intersection function."""
    # Non-intersecting rectangles
    a = (0, 0, 10, 10)  # Left-top-right-bottom
    b = (15, 15, 10, 10)
    assert rects_intersect(a, b) is False
    
    # Intersecting rectangles
    a = (0, 0, 20, 20)
    b = (10, 10, 20, 20)
    assert rects_intersect(a, b) is True
    
    # One inside other
    a = (0, 0, 30, 30)
    b = (10, 10, 10, 10)
    assert rects_intersect(a, b) is True


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    # Test top boundary collision
    bird.y = -10.0  # Bird's top is above screen
    assert bird_hits_boundary(bird, 600) is True
    
    # Test bottom boundary collision
    bird.y = 590.0  # Bird's bottom is below screen
    assert bird_hits_boundary(bird, 600) is True
    
    # Test no collision
    bird.y = 300.0
    assert bird_hits_boundary(bird, 600) is False


def test_collision_bird_hits_pipe():
    """Test bird-pipe collision detection."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    pipe = Pipe(x=90.0, width=50, gap_y=200, gap_size=150)
    
    # Bird collides with upper pipe
    bird.y = 150.0  # Bird's bottom hits upper pipe
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird collides with lower pipe
    bird.y = 350.0  # Bird's top hits lower pipe
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird passes through gap (no collision)
    bird.y = 275.0  # Bird is within gap
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_initialization():
    """Test Game object initialization."""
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
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    pipe = game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_step_no_pipes():
    """Test game step with no pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial state
    assert game.state == 'running'
    
    # Step the game
    game.step()
    
    # Should still be running
    assert game.state == 'running'
    assert game.score == 0


def test_game_step_with_pipe():
    """Test game step with one pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Initial state
    assert game.state == 'running'
    assert len(game.pipes) == 1
    assert game.pipes[0].active is True
    assert game.pipes[0].scored is False
    
    # Step the game
    game.step()
    
    # Pipe should have moved
    assert game.pipes[0].x == 297.0  # 300 - 3.0
    
    # Bird should fall due to gravity
    assert game.bird.vy == 0.5  # Gravity applied
    assert game.bird.y == 0.5  # Starting y = 0, vy = 0.5


def test_game_flap():
    """Test game flap functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial velocity
    assert game.bird.vy == 0.0
    
    # Flap
    game.flap()
    
    # Velocity should be set to flap impulse
    assert game.bird.vy == game.bird.flap_impulse


def test_game_scoring():
    """Test game scoring when bird passes pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Move bird past pipe
    game.bird.x = 340  # Past the pipe's right edge
    game.bird.y = 300  # Within the gap
    
    # Step to trigger scoring
    game.step()
    
    # Score should increase
    assert game.score == 1
    assert pipe.scored is True


def test_game_collision_detection():
    """Test game collision detection."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Position bird to collide with pipe
    game.bird.x = 300  # Aligned with pipe
    game.bird.y = 150  # Collides with upper pipe
    
    # Step to detect collision
    game.step()
    
    # Game should be over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_boundary_collision():
    """Test game boundary collision detection."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Position bird to hit bottom boundary
    game.bird.y = 600  # Bird's bottom touches bottom boundary
    
    # Step to detect collision
    game.step()
    
    # Game should be over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and score
    pipe = game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    game.bird.x = 340
    game.step()
    
    # Verify state before reset
    assert game.score == 1
    assert len(game.pipes) == 1
    assert game.state == 'running'
    
    # Reset the game
    game.reset()
    
    # Verify state after reset
    assert game.score == 0
    assert len(game.pipes) == 0
    assert game.state == 'running'
    assert game.bird.x == 100.0  # Default starting position
    assert game.bird.y == 300.0
    assert game.bird.vy == 0.0
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_game_completion():
    """Test game completion when no pipes remain."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.end_when_no_pipes = True
    
    # Add a pipe and move it off-screen
    game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    game.pipes[0].x = -50  # Move pipe off-screen
    
    # Step to trigger completion
    game.step()
    
    # Game should be completed
    assert game.state == 'completed'