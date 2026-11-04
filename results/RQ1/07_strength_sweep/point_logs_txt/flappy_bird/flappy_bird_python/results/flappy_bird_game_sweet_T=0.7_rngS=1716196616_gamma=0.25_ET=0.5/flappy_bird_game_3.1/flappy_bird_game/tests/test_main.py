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
    """Test Bird position update based on velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_y = bird.y
    bird.vy = 5.0
    bird.update_position()
    assert bird.y == initial_y + bird.vy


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
    initial_x = pipe.x
    dx = 2.0
    pipe.move(dx)
    assert pipe.x == initial_x + dx


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    assert gap_top == 250 - 150 / 2
    assert gap_bottom == 250 + 150 / 2


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    world_height = 600
    upper_rect, lower_rect = pipe.body_regions(world_height)
    expected_upper_bottom = 250 - 150 / 2
    expected_lower_top = 250 + 150 / 2
    assert upper_rect[0] == 300  # left
    assert upper_rect[1] == 0   # top
    assert upper_rect[2] == 350  # right
    assert upper_rect[3] == expected_upper_bottom  # bottom
    assert lower_rect[0] == 300  # left
    assert lower_rect[1] == expected_lower_top  # top
    assert lower_rect[2] == 350  # right
    assert lower_rect[3] == world_height  # bottom


def test_collision_bird_boundary():
    """Test bird boundary collision detection."""
    # Bird above top boundary
    bird = Bird(x=100, y=0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird below bottom boundary
    bird = Bird(x=100, y=600, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird within boundaries
    bird = Bird(x=100, y=300, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is False


def test_collision_bird_pipe():
    """Test bird pipe collision detection."""
    # Bird collides with upper pipe
    bird = Bird(x=320, y=200, width=30, height=20)
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird collides with lower pipe
    bird = Bird(x=320, y=350, width=30, height=20)
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird does not collide with pipe
    bird = Bird(x=320, y=275, width=30, height=20)
    pipe = Pipe(x=300, width=50, gap_y=250, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_rects_intersect():
    """Test rectangle intersection function."""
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
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 2.0
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding a pipe to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    pipe = game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_basic():
    """Test basic game step functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Initial state
    state = game.get_state()
    assert state['bird']['x'] == 100
    assert state['bird']['y'] == 300
    assert state['bird']['vy'] == 0.0
    assert state['game_over'] is False
    assert state['score'] == 0
    
    # Step the game
    game.step()
    
    # After one step
    state = game.get_state()
    assert state['bird']['y'] == 300  # No flap yet, so no change in y
    assert state['bird']['vy'] == 0.5  # Gravity applied
    assert state['game_over'] is False
    assert state['score'] == 0


def test_game_flap():
    """Test Bird flap in game context."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Initial state
    state = game.get_state()
    assert state['bird']['vy'] == 0.0
    
    # Flap
    game.flap()
    
    # After flap
    state = game.get_state()
    assert state['bird']['vy'] == -8.0  # Flap impulse


def test_game_step_with_gravity():
    """Test game step with gravity application."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Apply flap to get some velocity
    game.flap()
    game.step()  # First step applies gravity
    
    state = game.get_state()
    assert state['bird']['vy'] == -8.0 + 0.5  # Flap impulse + gravity
    assert state['bird']['y'] == 300 + (-8.0 + 0.5)  # Position updated with new velocity


def test_game_pipe_movement():
    """Test pipe movement during game steps."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    pipe = game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Check initial position
    assert pipe.x == 300
    
    # Step the game
    game.step()
    
    # Check that pipe moved
    assert pipe.x == 300 + 2.0  # pipe_speed added


def test_game_scoring():
    """Test game scoring when bird passes a pipe."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    pipe = game.add_pipe(x=100, width=50, gap_y=250, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = 125  # Past the pipe's right edge
    game.bird.y = 250  # Within gap vertically
    
    # Step until pipe is scored
    game.step()  # This should score the pipe
    
    # Check that score is incremented
    assert game.score == 1
    assert pipe.scored is True


def test_game_collision_detection():
    """Test game collision detection."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=100, width=50, gap_y=250, gap_size=150)
    
    # Move bird into collision position
    game.bird.x = 120
    game.bird.y = 200  # Collide with upper pipe
    
    # Step to trigger collision
    game.step()
    
    # Check that game is over and bird is marked as collided
    state = game.get_state()
    assert state['game_over'] is True
    assert game.bird.collided is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.add_pipe(x=100, width=50, gap_y=250, gap_size=150)
    game.flap()
    game.step()
    
    # Modify game state
    game.score = 10
    game.bird.x = 200
    
    # Reset
    game.reset()
    
    # Check that everything is reset
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0.0
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.bird.alive is True
    assert game.bird.collided is False


def test_game_completion():
    """Test game completion when no pipes remain and end_when_no_pipes is True."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.end_when_no_pipes = True
    
    # Add a pipe and move it off-screen
    game.add_pipe(x=-100, width=50, gap_y=250, gap_size=150)
    game.step()  # Move pipe off-screen
    
    # Step until no active pipes remain
    game.step()
    
    # Check that game is completed
    state = game.get_state()
    assert state['completed'] is True
    assert game.state == 'completed'