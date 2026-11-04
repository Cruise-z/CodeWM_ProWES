"""
Automated tests for the Flappy Bird game implementation.
Tests cover core logic and determinism of the game mechanics.
"""

from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird
from flappy_bird_game.collision import bird_hits_boundary, bird_hits_pipe, rects_intersect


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
    """Test Bird flap behavior."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_vy = bird.vy
    bird.flap()
    assert bird.vy == initial_vy - bird.flap_impulse


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_vy = bird.vy
    gravity = 0.5
    bird.apply_gravity(gravity)
    assert bird.vy == initial_vy + gravity


def test_bird_update_position():
    """Test Bird position update after gravity and flap."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_y = bird.y
    initial_vy = bird.vy
    
    # Apply gravity
    bird.apply_gravity(0.5)
    bird.update_position()
    
    assert bird.y == initial_y + initial_vy + 0.5
    assert bird.vy == initial_vy + 0.5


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
    bird.vy = 5.0
    bird.alive = False
    bird.collided = True
    
    bird.reset(x=200, y=400)
    assert bird.x == 200
    assert bird.y == 400
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe initialization and properties."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    assert pipe.x == 200
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    initial_x = pipe.x
    dx = 2.0
    pipe.move(dx)
    assert pipe.x == initial_x + dx


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250 - 150 / 2
    assert gap_bottom == 250 + 150 / 2


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    upper_rect, lower_rect = pipe.body_regions(world_height=600)
    # Upper pipe region
    assert upper_rect[0] == 200  # left
    assert upper_rect[1] == 0   # top
    assert upper_rect[2] == 250  # right
    assert upper_rect[3] == 175  # bottom (gap_y - gap_size/2)
    # Lower pipe region
    assert lower_rect[0] == 200  # left
    assert lower_rect[1] == 425  # top (gap_y + gap_size/2)
    assert lower_rect[2] == 250  # right
    assert lower_rect[3] == 600  # bottom


def test_collision_rects_intersect():
    """Test rectangle intersection function."""
    # Non-intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (15, 15, 25, 25)
    assert rects_intersect(rect_a, rect_b) is False
    
    # Intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b) is True
    
    # Touching rectangles (should not intersect)
    rect_a = (0, 0, 10, 10)
    rect_b = (10, 0, 20, 10)
    assert rects_intersect(rect_a, rect_b) is False


def test_bird_hits_boundary():
    """Test boundary collision detection."""
    # Bird inside world
    bird = Bird(x=100, y=300, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is False
    
    # Bird hitting top boundary
    bird = Bird(x=100, y=0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird hitting bottom boundary
    bird = Bird(x=100, y=580, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True


def test_bird_hits_pipe_upper():
    """Test collision with upper pipe region."""
    bird = Bird(x=210, y=150, width=30, height=20)
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_bird_hits_pipe_lower():
    """Test collision with lower pipe region."""
    bird = Bird(x=210, y=450, width=30, height=20)
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_bird_passes_pipe_without_collision():
    """Test bird passing pipe without collision."""
    bird = Bird(x=260, y=300, width=30, height=20)
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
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
    assert game.bird.width == 30
    assert game.bird.height == 20
    assert game.pipes == []
    assert game.score == 0
    assert game.state == "running"
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    pipe = game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 200
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_without_collision():
    """Test stepping game without collision."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    initial_score = game.score
    initial_bird_y = game.bird.y
    
    game.step()
    
    # Bird should fall due to gravity
    assert game.bird.y > initial_bird_y
    # Score shouldn't change
    assert game.score == initial_score
    # Game should continue running
    assert game.state == "running"


def test_game_flap():
    """Test bird flapping."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    initial_vy = game.bird.vy
    game.flap()
    assert game.bird.vy == initial_vy - game.bird.flap_impulse


def test_game_boundary_collision():
    """Test game over due to boundary collision."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    # Move bird to top boundary
    game.bird.y = 0
    game.bird.vy = -5.0  # Moving up
    game.step()
    assert game.bird.collided is True
    assert game.state == "game_over"


def test_game_pipe_collision():
    """Test game over due to pipe collision."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    pipe = game.add_pipe(x=100, width=50, gap_y=300, gap_size=150)
    # Position bird to collide with pipe
    game.bird.x = 110
    game.bird.y = 280
    game.step()
    assert game.bird.collided is True
    assert game.state == "game_over"
    assert pipe.active is False


def test_game_scoring():
    """Test scoring when bird passes pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    pipe = game.add_pipe(x=100, width=50, gap_y=300, gap_size=150)
    # Position bird at the right edge of pipe (before scoring)
    game.bird.x = 149
    game.bird.y = 300
    game.step()
    assert game.score == 0
    assert pipe.scored is False
    # Move bird past the pipe (should score)
    game.bird.x = 151
    game.step()
    assert game.score == 1
    assert pipe.scored is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=100, width=50, gap_y=300, gap_size=150)
    game.bird.x = 200
    game.bird.y = 400
    game.bird.vy = 5.0
    game.bird.collided = True
    game.score = 5
    game.state = "game_over"
    
    game.reset()
    
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0.0
    assert game.bird.collided is False
    assert game.pipes == []
    assert game.score == 0
    assert game.state == "running"


def test_game_completion():
    """Test game completion when no pipes are active."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.end_when_no_pipes = True
    game.add_pipe(x=100, width=50, gap_y=300, gap_size=150)
    # Move pipe off screen
    game.pipes[0].x = -50
    game.pipes[0].active = False
    game.step()
    assert game.state == "completed"


def test_game_get_state():
    """Test game state retrieval."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    state = game.get_state()
    assert "score" in state
    assert "game_over" in state
    assert "completed" in state
    assert "bird" in state
    assert "pipes" in state
    assert state["score"] == 0
    assert state["game_over"] is False
    assert state["completed"] is False
    assert "x" in state["bird"]
    assert "y" in state["bird"]
    assert "vy" in state["bird"]
    assert "alive" in state["bird"]
    assert "collided" in state["bird"]
    assert isinstance(state["pipes"], list)