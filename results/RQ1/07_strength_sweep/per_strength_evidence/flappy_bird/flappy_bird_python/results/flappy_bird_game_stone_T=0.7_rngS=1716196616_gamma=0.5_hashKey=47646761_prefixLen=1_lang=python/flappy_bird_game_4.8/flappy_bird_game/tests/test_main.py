"""
Test suite for the Flappy Bird game implementation.
This module contains deterministic tests for all core game mechanics
using pytest.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


def test_bird_initialization():
    """Test Bird initialization with default values."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test Bird flap impulse mechanics."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Initial state
    assert bird.vy == 0
    
    # Apply flap
    bird.flap()
    
    # Velocity should change
    assert bird.vy == -8.0  # Default flap_impulse


def test_bird_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Apply gravity
    bird.apply_gravity(0.5)
    
    # Velocity should increase
    assert bird.vy == 0.5


def test_bird_movement():
    """Test Bird position update after gravity and flap."""
    bird = Bird(x=100, y=300, width=30, height=20)
    
    # Apply gravity twice
    bird.apply_gravity(0.5)
    bird.update_position()
    
    # Position should change
    assert bird.y == 300.5
    
    # Apply flap
    bird.flap()
    bird.update_position()
    
    # Position should change again
    assert bird.y == 292.5


def test_bird_boundaries():
    """Test Bird boundary collisions."""
    # Top boundary
    bird = Bird(x=100, y=0, width=30, height=20)
    assert bird.bounds()[1] == 0  # Top y coordinate
    
    # Bottom boundary (assuming world height is 600)
    bird = Bird(x=100, y=580, width=30, height=20)
    assert bird.bounds()[3] == 600  # Bottom y coordinate (y + height)


def test_pipe_initialization():
    """Test Pipe initialization with default values."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_movement():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Move pipe
    pipe.move(-2.0)
    
    # Position should change
    assert pipe.x == 298.0


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 200
    assert gap_bottom == 350


def test_pipe_body_regions():
    """Test Pipe body regions calculation."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(600)
    
    # Upper pipe rect (x, y, width, height)
    assert upper_rect[0] == 300  # x
    assert upper_rect[1] == 0    # y (top of screen)
    assert upper_rect[2] == 50   # width
    assert upper_rect[3] == 200  # height (to gap_y)
    
    # Lower pipe rect (x, y, width, height)
    assert lower_rect[0] == 300  # x
    assert lower_rect[1] == 350  # y (gap_y + gap_size)
    assert lower_rect[2] == 50   # width
    assert lower_rect[3] == 250  # height (world_height - (gap_y + gap_size))


def test_collision_rects_intersect():
    """Test rectangle intersection function."""
    from flappy_bird_game.collision import rects_intersect
    
    # Non-intersecting rectangles
    rect1 = (0, 0, 10, 10)
    rect2 = (15, 15, 10, 10)
    assert rects_intersect(rect1, rect2) is False
    
    # Intersecting rectangles
    rect1 = (0, 0, 10, 10)
    rect2 = (5, 5, 10, 10)
    assert rects_intersect(rect1, rect2) is True
    
    # One inside another
    rect1 = (0, 0, 20, 20)
    rect2 = (5, 5, 10, 10)
    assert rects_intersect(rect1, rect2) is True


def test_collision_bird_boundary():
    """Test Bird boundary collision detection."""
    from flappy_bird_game.collision import bird_hits_boundary
    
    # Bird hitting top boundary
    bird = Bird(x=100, y=0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird not hitting boundary
    bird = Bird(x=100, y=100, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is False


def test_collision_bird_pipe():
    """Test Bird-pipe collision detection."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    # Create bird and pipe
    bird = Bird(x=100, y=300, width=30, height=20)
    pipe = Pipe(x=90, width=50, gap_y=200, gap_size=150)
    
    # Bird should hit the pipe body
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Move bird away from pipe
    bird.x = 200
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_initialization():
    """Test Game initialization with default values."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 2.0
    assert game.bird is not None
    assert len(game.pipes) == 0
    assert game.score == 0
    assert game.state == "running"
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    pipe = game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    assert len(game.pipes) == 1
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_step_without_pipes():
    """Test Game stepping without pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Initial state
    state = game.get_state()
    assert state["game_over"] is False
    assert state["score"] == 0
    assert state["bird"]["x"] == 100
    assert state["bird"]["y"] == 300
    
    # Step game
    game.step()
    
    # Bird should fall due to gravity
    state = game.get_state()
    assert state["bird"]["y"] > 300


def test_game_flap():
    """Test Game flap action."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Get initial bird velocity
    initial_velocity = game.bird.vy
    
    # Perform flap
    game.flap()
    
    # Velocity should change
    assert game.bird.vy != initial_velocity
    assert game.bird.vy == -8.0  # Default flap_impulse


def test_game_scoring():
    """Test Game scoring when passing pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    game.add_pipe(x=200, width=50, gap_y=200, gap_size=150)
    
    # Move bird past pipe
    game.bird.x = 220  # Past pipe edge
    
    # Step to trigger scoring
    game.step()
    
    # Score should be updated
    assert game.score == 1


def test_game_collision():
    """Test Game collision detection."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe that will cause collision
    game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    
    # Position bird to hit pipe
    game.bird.x = 100
    game.bird.y = 200
    
    # Step to trigger collision
    game.step()
    
    # Game should be over
    assert game.state == "game_over"
    assert game.bird.collided is True


def test_game_reset():
    """Test Game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe and score
    game.add_pipe(x=200, width=50, gap_y=200, gap_size=150)
    game.bird.x = 220  # Past pipe edge
    game.step()  # Trigger scoring
    
    # Verify game has state
    assert game.score == 1
    assert len(game.pipes) == 1
    
    # Reset game
    game.reset()
    
    # Game should be reset to initial state
    assert game.score == 0
    assert len(game.pipes) == 0
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.state == "running"


def test_game_completion():
    """Test Game completion when no pipes remain."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.end_when_no_pipes = True
    
    # Step game with no pipes
    game.step()
    
    # Game should be completed
    assert game.state == "completed"