"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game.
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
    """Test Bird initialization with default values."""
    bird = Bird(x=100, y=300, width=30, height=30)
    assert bird.x == 100
    assert bird.y == 300
    assert bird.vy == 0
    assert bird.width == 30
    assert bird.height == 30
    assert bird.alive is True
    assert bird.collided is False


def test_bird_flap():
    """Test Bird flap behavior."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_vy = bird.vy
    bird.flap()
    assert bird.vy == initial_vy - bird.flap_impulse


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_vy = bird.vy
    gravity = 0.5
    bird.apply_gravity(gravity)
    assert bird.vy == initial_vy + gravity


def test_bird_update_position():
    """Test Bird position update after gravity and flap."""
    bird = Bird(x=100, y=300, width=30, height=30)
    initial_y = bird.y
    initial_vy = bird.vy
    
    # Apply gravity
    bird.apply_gravity(0.5)
    # Update position
    bird.update_position()
    
    assert bird.y == initial_y + initial_vy + 0.5


def test_bird_bounds():
    """Test Bird bounding box calculation."""
    bird = Bird(x=100, y=300, width=30, height=30)
    left, top, right, bottom = bird.bounds()
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 330


def test_bird_reset():
    """Test Bird reset functionality."""
    bird = Bird(x=100, y=300, width=30, height=30)
    bird.vy = 5
    bird.alive = False
    bird.collided = True
    
    bird.reset(x=200, y=400)
    assert bird.x == 200
    assert bird.y == 400
    assert bird.vy == 0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe initialization."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    initial_x = pipe.x
    dx = 3.0
    pipe.move(dx)
    assert pipe.x == initial_x - dx


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250 - 150 / 2
    assert gap_bottom == 250 + 150 / 2


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    world_height = 600
    upper_rect, lower_rect = pipe.body_regions(world_height)
    
    # Upper pipe region (from top to gap_top)
    expected_upper_left = 300
    expected_upper_top = 0
    expected_upper_right = 360
    expected_upper_bottom = 175  # 250 - 150/2
    
    assert upper_rect[0] == expected_upper_left
    assert upper_rect[1] == expected_upper_top
    assert upper_rect[2] == expected_upper_right
    assert upper_rect[3] == expected_upper_bottom
    
    # Lower pipe region (from gap_bottom to bottom)
    expected_lower_left = 300
    expected_lower_top = 425  # 250 + 150/2
    expected_lower_right = 360
    expected_lower_bottom = 600
    
    assert lower_rect[0] == expected_lower_left
    assert lower_rect[1] == expected_lower_top
    assert lower_rect[2] == expected_lower_right
    assert lower_rect[3] == expected_lower_bottom


def test_collision_rects_intersect():
    """Test rectangle intersection logic."""
    # Non-intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (15, 15, 25, 25)
    assert rects_intersect(rect_a, rect_b) is False
    
    # Intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b) is True
    
    # Touching edges (should not intersect)
    rect_a = (0, 0, 10, 10)
    rect_b = (10, 0, 20, 10)
    assert rects_intersect(rect_a, rect_b) is False


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    # Bird above top boundary
    bird = Bird(x=100, y=0, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird below bottom boundary
    bird = Bird(x=100, y=600, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird within boundaries
    bird = Bird(x=100, y=300, width=30, height=30)
    assert bird_hits_boundary(bird, 600) is False


def test_collision_bird_hits_pipe():
    """Test bird pipe collision detection."""
    # Create a pipe
    pipe = Pipe(x=300, width=60, gap_y=250, gap_size=150)
    world_height = 600
    
    # Bird collides with upper pipe
    bird = Bird(x=320, y=170, width=30, height=30)
    assert bird_hits_pipe(bird, pipe, world_height) is True
    
    # Bird collides with lower pipe
    bird = Bird(x=320, y=430, width=30, height=30)
    assert bird_hits_pipe(bird, pipe, world_height) is True
    
    # Bird does not collide with pipe (in gap)
    bird = Bird(x=320, y=275, width=30, height=30)
    assert bird_hits_pipe(bird, pipe, world_height) is False
    
    # Bird does not collide with pipe (off-screen)
    bird = Bird(x=500, y=300, width=30, height=30)
    assert bird_hits_pipe(bird, pipe, world_height) is False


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
    assert game.bird is not None
    assert isinstance(game.bird, Bird)
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is True


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    pipe = game.add_pipe(x=300, width=60, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 60
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_without_pipes():
    """Test game step when no pipes exist."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial state
    state = game.get_state()
    assert state['game_over'] is False
    assert state['completed'] is False
    assert state['score'] == 0
    
    # Step the game
    game.step()
    
    # State should remain running
    state = game.get_state()
    assert state['game_over'] is False
    assert state['completed'] is False
    assert state['score'] == 0


def test_game_step_with_collision():
    """Test game step with boundary collision."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Move bird to hit bottom boundary
    game.bird.y = 600
    game.bird.vy = 0
    
    # Step the game
    game.step()
    
    # Should detect collision and set game over
    state = game.get_state()
    assert state['game_over'] is True
    assert game.bird.collided is True


def test_game_step_with_pipe_collision():
    """Test game step with pipe collision."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe that will cause collision
    pipe = game.add_pipe(x=100, width=60, gap_y=300, gap_size=150)
    
    # Position bird to collide with pipe
    game.bird.x = 120
    game.bird.y = 300
    
    # Step the game
    game.step()
    
    # Should detect collision and set game over
    state = game.get_state()
    assert state['game_over'] is True
    assert game.bird.collided is True


def test_game_flap():
    """Test bird flap action."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    initial_vy = game.bird.vy
    game.flap()
    
    assert game.bird.vy == initial_vy - game.bird.flap_impulse


def test_game_scoring():
    """Test scoring mechanism."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=100, width=60, gap_y=300, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = 160  # Past the pipe's right edge
    game.bird.y = 300
    
    # Step until pipe is scored
    game.step()
    
    # Score should increase
    assert game.score == 1
    assert pipe.scored is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and score
    pipe = game.add_pipe(x=100, width=60, gap_y=300, gap_size=150)
    game.bird.x = 160
    game.step()
    
    # Verify state before reset
    assert game.score == 1
    assert game.state == 'running'
    assert game.pipes[0].scored is True
    
    # Reset the game
    game.reset()
    
    # Verify state after reset
    assert game.score == 0
    assert game.state == 'running'
    assert game.pipes == []
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.bird.x == 100  # Default bird position
    assert game.bird.y == 300  # Default bird position


def test_game_completion():
    """Test game completion when no pipes remain."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.end_when_no_pipes = True
    
    # Add a pipe and move it off screen
    pipe = game.add_pipe(x=-100, width=60, gap_y=300, gap_size=150)
    
    # Step until pipe is removed
    for _ in range(10):
        game.step()
    
    # Game should be completed
    state = game.get_state()
    assert state['completed'] is True
    assert game.state == 'completed'


def test_game_get_state():
    """Test game state retrieval."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    state = game.get_state()
    assert 'game_over' in state
    assert 'completed' in state
    assert 'score' in state
    assert 'bird' in state
    assert 'pipes' in state
    
    # Check default values
    assert state['game_over'] is False
    assert state['completed'] is False
    assert state['score'] == 0
    assert state['bird']['x'] == 100
    assert state['bird']['y'] == 300
    assert state['bird']['vy'] == 0
    assert state['bird']['alive'] is True
    assert state['pipes'] == []