"""
Automated test suite for the Flappy Bird game implementation.
Tests cover core game mechanics including bird physics, pipe movement,
collision detection, scoring, and game state transitions.
All tests are deterministic and use the step-based API.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird


def test_bird_initialization():
    """Test Bird object initialization with default values."""
    bird = Bird(x=100, y=300, width=30, height=20)
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test Bird flap impulse behavior."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_vy = bird.vy
    
    # Flap should change velocity
    bird.flap()
    assert bird.vy < initial_vy  # Should decrease (negative impulse)


def test_bird_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_y = bird.y
    initial_vy = bird.vy
    
    # Apply gravity
    gravity = 0.5
    bird.apply_gravity(gravity)
    
    # Velocity should increase (falling)
    assert bird.vy > initial_vy
    
    # Position should change based on velocity
    expected_y_change = initial_vy + gravity
    assert bird.y == initial_y + expected_y_change


def test_bird_update_position():
    """Test Bird position update after applying gravity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_y = bird.y
    initial_vy = bird.vy
    
    # Update position with current velocity
    bird.update_position()
    
    # Position should reflect velocity
    assert bird.y == initial_y + initial_vy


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
    bird.vy = 5
    bird.alive = False
    bird.collided = True
    
    # Reset to new position
    bird.reset(x=200, y=400)
    
    assert bird.x == 200
    assert bird.y == 400
    assert bird.vy == 0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe object initialization."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    initial_x = pipe.x
    
    # Move pipe left by 2 units
    pipe.move(-2)
    
    assert pipe.x == initial_x - 2


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 200
    assert gap_bottom == 350


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    world_height = 600
    
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper pipe region
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0    # top
    assert upper_rect[2] == 350  # right
    assert upper_rect[3] == 200  # bottom (gap_y)
    
    # Lower pipe region
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == 350  # top (gap_y + gap_size)
    assert lower_rect[2] == 350  # right
    assert lower_rect[3] == 600  # bottom (world_height)


def test_collision_rects_intersect():
    """Test rectangle intersection function."""
    from flappy_bird_game.collision import rects_intersect
    
    # Non-intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (15, 15, 25, 25)
    assert rects_intersect(rect_a, rect_b) is False
    
    # Intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b) is True
    
    # Touching rectangles (edge case)
    rect_a = (0, 0, 10, 10)
    rect_b = (10, 0, 20, 10)
    assert rects_intersect(rect_a, rect_b) is False  # Not counting edges as intersecting


def test_bird_hits_boundary():
    """Test Bird boundary collision detection."""
    from flappy_bird_game.collision import bird_hits_boundary
    
    # Bird at top boundary
    bird = Bird(x=100, y=0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird below bottom boundary
    bird = Bird(x=100, y=600, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird within boundaries
    bird = Bird(x=100, y=300, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is False


def test_bird_hits_pipe_upper():
    """Test Bird collision with upper pipe region."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    # Bird collides with upper pipe
    bird = Bird(x=320, y=180, width=30, height=20)
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_bird_hits_pipe_lower():
    """Test Bird collision with lower pipe region."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    # Bird collides with lower pipe
    bird = Bird(x=320, y=370, width=30, height=20)
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_bird_passes_pipe_scoring():
    """Test Bird scoring when passing through pipe."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    # Bird passes through pipe (right side)
    bird = Bird(x=360, y=300, width=30, height=20)
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Bird hasn't passed the pipe yet (still to the left of the trailing edge)
    assert bird_hits_pipe(bird, pipe, 600) is False
    assert pipe.scored is False
    
    # Move bird past trailing edge
    bird.x = 370
    assert bird_hits_pipe(bird, pipe, 600) is False
    assert pipe.scored is True


def test_game_initialization():
    """Test Game object initialization."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 2.0
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.pipes == []
    assert game.score == 0
    assert game.state == "running"
    assert game.end_when_no_pipes is True


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    pipe = game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150


def test_game_step_basic():
    """Test basic game stepping with no pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Initial state
    initial_bird_y = game.bird.y
    initial_bird_vy = game.bird.vy
    
    # Step game
    game.step()
    
    # Bird should fall due to gravity
    assert game.bird.y > initial_bird_y
    assert game.bird.vy > initial_bird_vy


def test_game_flap():
    """Test Bird flap action."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    initial_vy = game.bird.vy
    
    game.flap()
    
    # Bird velocity should decrease (upward impulse)
    assert game.bird.vy < initial_vy


def test_game_boundary_collision():
    """Test game over when Bird hits boundary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Make bird hit top boundary immediately
    game.bird.y = -10
    game.bird.vy = 0
    
    game.step()
    
    assert game.state == "game_over"
    assert game.bird.collided is True


def test_game_pipe_collision():
    """Test game over when Bird collides with pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    
    # Position bird to collide with pipe
    game.bird.x = 110
    game.bird.y = 250
    
    game.step()
    
    assert game.state == "game_over"
    assert game.bird.collided is True


def test_game_scoring():
    """Test scoring when Bird passes through pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    
    # Position bird to pass through pipe
    game.bird.x = 160  # Past the pipe's right edge
    game.bird.y = 300
    
    game.step()
    
    assert game.score == 1
    assert pipe.scored is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add a pipe and score
    pipe = game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    game.bird.x = 160
    game.bird.y = 300
    game.step()
    
    # Reset game
    game.reset()
    
    # State should be reset
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.pipes == []
    assert game.score == 0
    assert game.state == "running"


def test_game_get_state():
    """Test getting game state dictionary."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    
    state = game.get_state()
    
    assert "bird" in state
    assert "pipes" in state
    assert "score" in state
    assert "state" in state
    assert state["score"] == 0
    assert state["state"] == "running"
    assert len(state["pipes"]) == 1