"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird
from flappy_bird_game.collision import bird_hits_boundary, bird_hits_pipe


def test_bird_initialization():
    """Test Bird initialization and basic properties."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    assert bird.x == 100.0
    assert bird.y == 300.0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False
    assert bird.vy == 0.0


def test_bird_flap():
    """Test Bird flap impulse behavior."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    # Initial state
    assert bird.vy == 0.0
    
    # Apply flap
    bird.flap()
    
    # Should have positive velocity (upward)
    assert bird.vy == bird.flap_impulse


def test_bird_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    # Apply gravity
    gravity = 0.5
    bird.apply_gravity(gravity)
    
    # Velocity should increase (negative because Y axis points down)
    assert bird.vy == gravity


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    # Set velocity
    bird.vy = 5.0
    
    # Update position
    bird.update_position()
    
    # Position should move down
    assert bird.y == 305.0


def test_bird_bounds():
    """Test Bird bounding box calculation."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    left, top, right, bottom = bird.bounds()
    
    assert left == 100.0
    assert top == 300.0
    assert right == 130.0
    assert bottom == 320.0


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    # Change state
    bird.vy = 5.0
    bird.alive = False
    
    # Reset
    bird.reset(x=200.0, y=400.0)
    
    assert bird.x == 200.0
    assert bird.y == 400.0
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe initialization."""
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    
    assert pipe.x == 300.0
    assert pipe.width == 60
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_movement():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    
    # Move pipe
    dx = 3.0
    pipe.move(dx)
    
    # Position should decrease (moving left)
    assert pipe.x == 300.0 - dx


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 200.0
    assert gap_bottom == 350.0


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300.0, width=60, gap_y=200, gap_size=150)
    world_height = 600
    
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper pipe region
    assert upper_rect[0] == 300.0  # left
    assert upper_rect[1] == 0.0    # top
    assert upper_rect[2] == 360.0  # right
    assert upper_rect[3] == 200.0  # bottom
    
    # Lower pipe region
    assert lower_rect[0] == 300.0  # left
    assert lower_rect[1] == 350.0  # top
    assert lower_rect[2] == 360.0  # right
    assert lower_rect[3] == 600.0  # bottom


def test_collision_boundary():
    """Test boundary collision detection."""
    # Bird above top boundary
    bird = Bird(x=100.0, y=0.0, width=30, height=20)
    
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird below bottom boundary
    bird = Bird(x=100.0, y=600.0, width=30, height=20)
    
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird within boundaries
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    assert bird_hits_boundary(bird, 600) is False


def test_collision_pipe():
    """Test pipe collision detection."""
    # Create a pipe
    pipe = Pipe(x=100.0, width=60, gap_y=200, gap_size=150)
    
    # Bird collides with upper pipe
    bird = Bird(x=120.0, y=150.0, width=30, height=20)
    
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird collides with lower pipe
    bird = Bird(x=120.0, y=370.0, width=30, height=20)
    
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird passes through gap
    bird = Bird(x=120.0, y=275.0, width=30, height=20)
    
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_rect_intersection():
    """Test rectangle intersection helper function."""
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
    """Test Game initialization."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 3.0
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    pipe = game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_step_basic():
    """Test basic game stepping functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Initial state
    initial_state = game.get_state()
    assert initial_state['bird']['x'] == 100.0
    assert initial_state['bird']['y'] == 300.0
    assert initial_state['bird']['vy'] == 0.0
    assert initial_state['score'] == 0
    assert initial_state['state'] == 'running'
    
    # Step the game
    game.step()
    
    # Bird should fall due to gravity
    new_state = game.get_state()
    assert new_state['bird']['y'] > initial_state['bird']['y']
    assert new_state['bird']['vy'] == game.gravity


def test_game_flap():
    """Test bird flapping mechanism."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial state
    initial_state = game.get_state()
    assert initial_state['bird']['vy'] == 0.0
    
    # Flap
    game.flap()
    
    # Bird should go up
    new_state = game.get_state()
    assert new_state['bird']['vy'] == game.bird.flap_impulse


def test_game_collision_detection():
    """Test collision detection during gameplay."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe that will cause collision
    game.add_pipe(x=100, width=60, gap_y=50, gap_size=150)
    
    # Move bird to collide with pipe
    game.bird.x = 120
    game.bird.y = 50
    
    # Step to trigger collision
    game.step()
    
    # Game should be over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_scoring():
    """Test scoring when passing pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=100, width=60, gap_y=200, gap_size=150)
    
    # Position bird to pass through the pipe
    game.bird.x = 150  # Past the pipe's x position
    game.bird.y = 300  # In the middle of the gap
    
    # Step to trigger scoring
    game.step()
    
    # Should have scored
    assert game.score == 1
    assert pipe.scored is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and score
    game.add_pipe(x=100, width=60, gap_y=200, gap_size=150)
    game.bird.x = 150
    game.bird.y = 300
    game.step()
    
    # Verify game has changed
    assert game.score == 1
    assert game.state == 'running'
    
    # Reset
    game.reset()
    
    # Game should be back to initial state
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.bird.x == 100.0
    assert game.bird.y == 300.0
    assert game.bird.vy == 0.0
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_game_completion():
    """Test game completion when no active pipes remain."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.end_when_no_pipes = True
    
    # Add a pipe and move it off screen
    game.add_pipe(x=100, width=60, gap_y=200, gap_size=150)
    
    # Move the pipe off screen
    game.pipes[0].x = -100
    
    # Step until pipe is removed
    game.step()
    
    # Game should be completed since no active pipes remain
    assert game.state == 'completed'