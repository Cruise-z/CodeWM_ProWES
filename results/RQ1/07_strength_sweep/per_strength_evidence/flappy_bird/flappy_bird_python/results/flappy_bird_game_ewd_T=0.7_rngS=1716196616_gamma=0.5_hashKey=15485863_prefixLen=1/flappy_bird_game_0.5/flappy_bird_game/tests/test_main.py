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
    assert bird.vy == 0.0


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_velocity = bird.vy
    
    # Flap should change velocity
    bird.flap()
    assert bird.vy < initial_velocity
    
    # Flap again
    bird.flap()
    assert bird.vy < initial_velocity


def test_bird_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_y = bird.y
    initial_velocity = bird.vy
    
    # Apply gravity
    gravity = 0.5
    bird.apply_gravity(gravity)
    
    # Velocity should increase (fall faster)
    assert bird.vy > initial_velocity
    
    # Position should decrease (fall down)
    assert bird.y < initial_y


def test_bird_update_position():
    """Test Bird position update."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_y = bird.y
    initial_velocity = bird.vy
    
    # Update position
    bird.update_position()
    
    # Position should change based on velocity
    assert bird.y == initial_y + initial_velocity


def test_bird_boundaries():
    """Test Bird boundary checking."""
    bird = Bird(x=100, y=300, width=30, height=30)
    
    # Test top boundary
    bird.y = -10
    assert bird.bounds()[1] < 0  # top boundary
    
    # Test bottom boundary
    bird.y = 600
    assert bird.bounds()[3] > 600  # bottom boundary


def test_pipe_initialization():
    """Test Pipe initialization."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_movement():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    initial_x = pipe.x
    
    # Move pipe
    dx = 3.0
    pipe.move(dx)
    
    # X should decrease (moving left)
    assert pipe.x == initial_x - dx


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    # Gap top should be at gap_y - gap_size/2
    assert gap_top == 200 - 150 / 2
    
    # Gap bottom should be at gap_y + gap_size/2
    assert gap_bottom == 200 + 150 / 2


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    world_height = 600
    
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper rect should be from top to gap_top
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0   # top
    assert upper_rect[2] == 360  # right
    assert upper_rect[3] == 125  # bottom (gap_y - gap_size/2)
    
    # Lower rect should be from gap_bottom to bottom
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == 375  # top (gap_y + gap_size/2)
    assert lower_rect[2] == 360  # right
    assert lower_rect[3] == 600  # bottom


def test_collision_rects_intersect():
    """Test rectangle intersection function."""
    from flappy_bird_game.collision import rects_intersect
    
    # Non-intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (15, 15, 25, 25)
    assert not rects_intersect(rect_a, rect_b)
    
    # Intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b)
    
    # Touching rectangles (should not intersect)
    rect_a = (0, 0, 10, 10)
    rect_b = (10, 0, 20, 10)
    assert not rects_intersect(rect_a, rect_b)


def test_collision_bird_boundary():
    """Test Bird boundary collision detection."""
    from flappy_bird_game.collision import bird_hits_boundary
    
    # Bird above world
    bird = Bird(x=100, y=-10, width=30, height=30)
    assert bird_hits_boundary(bird, 600)
    
    # Bird below world
    bird = Bird(x=100, y=610, width=30, height=30)
    assert bird_hits_boundary(bird, 600)
    
    # Bird within world
    bird = Bird(x=100, y=300, width=30, height=30)
    assert not bird_hits_boundary(bird, 600)


def test_collision_bird_pipe():
    """Test Bird-pipe collision detection."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    # Bird collides with upper pipe
    bird = Bird(x=320, y=100, width=30, height=30)
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600)
    
    # Bird collides with lower pipe
    bird = Bird(x=320, y=400, width=30, height=30)
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600)
    
    # Bird does not collide with pipe
    bird = Bird(x=320, y=250, width=30, height=30)
    pipe = Pipe(x=300, width=60, gap_y=200, gap_size=150)
    assert not bird_hits_pipe(bird, pipe, 600)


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
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.width == 30
    assert game.bird.height == 30
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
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
    assert initial_state['score'] == 0
    assert initial_state['state'] == 'running'
    assert game.bird.alive is True
    
    # Step the game
    game.step()
    
    # State should have changed
    state = game.get_state()
    assert state['score'] == 0
    assert state['state'] == 'running'
    assert game.bird.alive is True
    assert game.bird.y > initial_state['bird']['y']  # Bird should fall


def test_game_flap():
    """Test Bird flap action in game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    initial_velocity = game.bird.vy
    
    # Flap
    game.flap()
    
    # Velocity should be negative (upward)
    assert game.bird.vy < initial_velocity


def test_game_scoring():
    """Test scoring when bird passes pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = 350  # Past the pipe's right edge
    game.bird.y = 200  # Within the gap
    
    # Step the game multiple times to trigger scoring
    for _ in range(10):
        game.step()
    
    # Score should be incremented
    assert game.score == 1
    assert pipe.scored is True


def test_game_collision_detection():
    """Test collision detection and game over state."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe that bird will hit
    game.add_pipe(x=100, width=60, gap_y=200, gap_size=150)
    
    # Position bird to hit the pipe
    game.bird.x = 130
    game.bird.y = 100  # Above the gap
    
    # Step until collision occurs
    while game.state == 'running':
        game.step()
    
    # Game should be over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and score
    game.add_pipe(x=300, width=60, gap_y=200, gap_size=150)
    game.bird.x = 350
    game.bird.y = 200
    
    # Step to score
    for _ in range(10):
        game.step()
    
    # Reset the game
    game.reset()
    
    # State should be reset
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_game_completion():
    """Test game completion when no pipes remain."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.end_when_no_pipes = True
    
    # Add a pipe and move it off-screen
    pipe = game.add_pipe(x=100, width=60, gap_y=200, gap_size=150)
    game.bird.x = 100  # Position bird to pass pipe
    
    # Step until pipe is off-screen and scored
    for _ in range(50):
        game.step()
    
    # Game should be completed now
    assert game.state == 'completed'