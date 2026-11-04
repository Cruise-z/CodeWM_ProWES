"""
Automated test suite for the Flappy Bird game implementation.
Tests cover core game mechanics including initialization, physics,
movement, collision detection, scoring, and state management.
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
    """Test Bird flap impulse behavior."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_vy = bird.vy
    bird.flap()
    assert bird.vy == initial_vy - bird.flap_impulse


def test_bird_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_vy = bird.vy
    gravity = 0.5
    bird.apply_gravity(gravity)
    assert bird.vy == initial_vy + gravity


def test_bird_update_position():
    """Test Bird position update with velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_y = bird.y
    initial_vy = bird.vy
    bird.update_position()
    assert bird.y == initial_y + initial_vy


def test_bird_bounds():
    """Test Bird bounding box calculation."""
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
    bird.reset(x=200, y=400)
    assert bird.x == 200
    assert bird.y == 400
    assert bird.vy == 0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe initialization and properties."""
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
    dx = 2.0
    pipe.move(dx)
    assert pipe.x == initial_x - dx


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
    # Upper pipe region (from top to gap_top)
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0   # top
    assert upper_rect[2] == 350  # right
    assert upper_rect[3] == 200  # bottom
    # Lower pipe region (from gap_bottom to bottom)
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == 350  # top
    assert lower_rect[2] == 350  # right
    assert lower_rect[3] == 600  # bottom


def test_collision_bird_boundary():
    """Test Bird boundary collision detection."""
    from flappy_bird_game.collision import bird_hits_boundary
    
    # Test collision with bottom boundary
    bird = Bird(x=100, y=600, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Test no collision with bottom boundary
    bird = Bird(x=100, y=500, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is False
    
    # Test collision with top boundary
    bird = Bird(x=100, y=-10, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Test no collision with top boundary
    bird = Bird(x=100, y=10, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is False


def test_collision_bird_pipe_upper():
    """Test Bird collision with upper pipe region."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    # Create a bird that collides with upper pipe
    bird = Bird(x=320, y=180, width=30, height=20)
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_collision_bird_pipe_lower():
    """Test Bird collision with lower pipe region."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    # Create a bird that collides with lower pipe
    bird = Bird(x=320, y=370, width=30, height=20)
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_collision_bird_pipe_no_collision():
    """Test Bird no collision with pipe."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    # Create a bird that does not collide with pipe
    bird = Bird(x=320, y=280, width=30, height=20)
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_initialization():
    """Test Game initialization."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 2.0
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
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


def test_game_step_without_pipes():
    """Test Game step with no pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    initial_score = game.score
    initial_bird_y = game.bird.y
    game.step()
    assert game.score == initial_score
    assert game.bird.y != initial_bird_y  # Bird should fall due to gravity
    assert game.state == "running"


def test_game_flap():
    """Test Game flap functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    initial_vy = game.bird.vy
    game.flap()
    assert game.bird.vy == initial_vy - game.bird.flap_impulse


def test_game_scoring():
    """Test Game scoring when bird passes pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    pipe = game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    # Move bird past the pipe
    game.bird.x = 120
    game.bird.y = 275  # Position in gap
    game.step()
    assert game.score == 1
    assert pipe.scored is True


def test_game_collision_with_boundary():
    """Test Game collision detection with world boundaries."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    # Move bird below the screen
    game.bird.y = 620
    game.step()
    assert game.state == "game_over"
    assert game.bird.collided is True


def test_game_collision_with_pipe():
    """Test Game collision detection with pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    pipe = game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    # Position bird to collide with pipe
    game.bird.x = 120
    game.bird.y = 200
    game.step()
    assert game.state == "game_over"
    assert game.bird.collided is True


def test_game_reset():
    """Test Game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    game.bird.x = 200
    game.bird.y = 400
    game.bird.vy = 5
    game.score = 10
    game.state = "game_over"
    game.reset()
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.pipes == []
    assert game.score == 0
    assert game.state == "running"


def test_game_get_state():
    """Test Game get_state method."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    state = game.get_state()
    assert "bird" in state
    assert "pipes" in state
    assert "score" in state
    assert "state" in state
    assert state["bird"]["x"] == 100
    assert state["bird"]["y"] == 300
    assert state["score"] == 0
    assert state["state"] == "running"