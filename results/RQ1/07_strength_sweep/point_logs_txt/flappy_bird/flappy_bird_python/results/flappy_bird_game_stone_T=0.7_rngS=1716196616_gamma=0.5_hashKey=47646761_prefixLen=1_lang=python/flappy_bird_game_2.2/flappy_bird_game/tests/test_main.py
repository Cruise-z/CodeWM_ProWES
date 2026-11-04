"""
Test suite for the Flappy Bird game implementation.
This module tests the deterministic behavior of the game mechanics
without any GUI or real-time input dependencies.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


def test_bird_initialization():
    """Test Bird initialization and basic properties."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.width == 30
    assert bird.height == 20
    assert bird.vy == 0
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    
    bird.flap()
    
    # After flap, velocity should be negative (upward)
    assert bird.vy < initial_velocity
    assert bird.vy == -8.0  # Default flap_impulse


def test_bird_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_y = bird.y
    initial_velocity = bird.vy
    
    # Apply gravity
    bird.apply_gravity(0.5)
    
    # Position should change due to velocity
    assert bird.y > initial_y
    # Velocity should increase (become more negative)
    assert bird.vy > initial_velocity


def test_bird_update_position():
    """Test Bird position update with velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_y = bird.y
    initial_velocity = bird.vy
    
    # Update position
    bird.update_position()
    
    # Position should have changed
    assert bird.y == initial_y + initial_velocity
    # Velocity should be unchanged
    assert bird.vy == initial_velocity


def test_bird_bounds():
    """Test Bird boundary calculation."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    left, top, right, bottom = bird.bounds()
    
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 320


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100, y=300, width=30, height=20)
    bird.vy = 5.0
    bird.alive = False
    bird.collided = True
    
    bird.reset(x=200, y=400)
    
    assert bird.x == 200
    assert bird.y == 400
    assert bird.vy == 0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe initialization and properties."""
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
    initial_x = pipe.x
    
    pipe.move(-3.0)
    
    assert pipe.x == initial_x - 3.0


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 200 - 150 / 2  # 125
    assert gap_bottom == 200 + 150 / 2  # 275


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(600)
    
    # Upper pipe rect: (x, 0, width, gap_top)
    assert upper_rect[0] == 300  # x
    assert upper_rect[1] == 0    # y
    assert upper_rect[2] == 60   # width
    assert upper_rect[3] == 125  # height (gap_top)
    
    # Lower pipe rect: (x, gap_bottom, width, world_height - gap_bottom)
    assert lower_rect[0] == 300  # x
    assert lower_rect[1] == 275  # y (gap_bottom)
    assert lower_rect[2] == 60   # width
    assert lower_rect[3] == 325  # height (world_height - gap_bottom)


def test_collision_bird_boundaries():
    """Test bird boundary collision detection."""
    from flappy_bird_game.collision import bird_hits_boundary
    
    # Test collision with bottom boundary
    bird = Bird(x=100, y=600, width=30, height=20)
    
    assert bird_hits_boundary(bird, 600) is True
    
    # Test no collision with bottom boundary
    bird.y = 500
    assert bird_hits_boundary(bird, 600) is False
    
    # Test collision with top boundary
    bird.y = 0
    assert bird_hits_boundary(bird, 600) is True


def test_collision_bird_pipe_upper():
    """Test bird collision with upper pipe."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    bird = Bird(x=100, y=100, width=30, height=20)
    pipe = Pipe(x=90, width=60, gap_y=200, gap_size=150)
    
    # Bird should hit upper pipe
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_collision_bird_pipe_lower():
    """Test bird collision with lower pipe."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    bird = Bird(x=100, y=300, width=30, height=20)
    pipe = Pipe(x=90, width=60, gap_y=200, gap_size=150)
    
    # Bird should hit lower pipe
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_collision_rects_intersect():
    """Test rectangle intersection function."""
    from flappy_bird_game.collision import rects_intersect
    
    # Rectangles intersect
    rect1 = (0, 0, 10, 10)
    rect2 = (5, 5, 10, 10)
    assert rects_intersect(rect1, rect2) is True
    
    # Rectangles don't intersect
    rect1 = (0, 0, 5, 5)
    rect2 = (10, 10, 5, 5)
    assert rects_intersect(rect1, rect2) is False
    
    # One rectangle inside another
    rect1 = (0, 0, 20, 20)
    rect2 = (5, 5, 10, 10)
    assert rects_intersect(rect1, rect2) is True


def test_game_initialization():
    """Test Game initialization."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 3.0
    assert game.bird.x == 100
    assert game.bird.y == 300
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


def test_game_step_without_pipes():
    """Test game step with no pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    initial_score = game.score
    initial_state = game.state
    
    game.step()
    
    # Score shouldn't change
    assert game.score == initial_score
    # Game should still be running
    assert game.state == initial_state


def test_game_step_with_pipes():
    """Test game step with pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    initial_score = game.score
    initial_state = game.state
    
    game.step()
    
    # Score shouldn't change yet
    assert game.score == initial_score
    # Game should still be running
    assert game.state == initial_state
    # Pipe should have moved
    assert game.pipes[0].x < 300


def test_game_flap():
    """Test game flap functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    initial_velocity = game.bird.vy
    
    game.flap()
    
    # Bird's velocity should change
    assert game.bird.vy < initial_velocity


def test_game_scoring():
    """Test scoring when bird passes pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Move the bird past the pipe
    game.bird.x = 350
    game.bird.y = 200
    
    # Step until the bird passes the pipe
    for _ in range(20):
        game.step()
        if game.score == 1:
            break
    
    # Score should be 1
    assert game.score == 1
    # Pipe should be marked as scored
    assert game.pipes[0].scored is True


def test_game_collision():
    """Test game collision detection."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe that will cause collision
    game.add_pipe(x=100, width=60, gap_y=200, gap_size=150)
    
    # Position bird to collide with the pipe
    game.bird.x = 120
    game.bird.y = 150
    
    # Step until collision occurs
    for _ in range(10):
        game.step()
        if game.state == 'game_over':
            break
    
    # Game should be over
    assert game.state == 'game_over'
    # Bird should be marked as collided
    assert game.bird.collided is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and score
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    game.bird.x = 350
    game.bird.y = 200
    
    # Step to get a score
    for _ in range(20):
        game.step()
        if game.score == 1:
            break
    
    # Reset the game
    game.reset()
    
    # Game should be reset to initial state
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0


def test_game_completion():
    """Test game completion when no pipes remain."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.end_when_no_pipes = True
    
    # Add a pipe and move it off screen
    game.add_pipe(x=-100, width=60, gap_y=200, gap_size=150)
    
    # Step until pipe is removed
    for _ in range(50):
        game.step()
        if len(game.pipes) == 0:
            break
    
    # Game should be completed
    assert game.state == 'completed'