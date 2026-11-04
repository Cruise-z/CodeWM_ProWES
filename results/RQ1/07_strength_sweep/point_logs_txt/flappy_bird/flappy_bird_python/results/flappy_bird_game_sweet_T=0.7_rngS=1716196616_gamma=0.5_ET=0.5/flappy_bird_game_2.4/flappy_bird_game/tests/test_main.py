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
    initial_velocity = bird.vy
    bird.flap()
    assert bird.vy == initial_velocity - bird.flap_impulse


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    gravity = 0.5
    bird.apply_gravity(gravity)
    assert bird.vy == initial_velocity + gravity


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_y = bird.y
    bird.vy = 5.0
    bird.update_position()
    assert bird.y == initial_y + bird.vy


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
    dx = 3.0
    pipe.move(dx)
    assert pipe.x == initial_x - dx


def test_pipe_gap_bounds():
    """Test Pipe gap boundary calculation."""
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
    from flappy_bird_game.collision import rects_intersect
    
    # Non-intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (15, 15, 25, 25)
    assert rects_intersect(rect_a, rect_b) is False
    
    # Intersecting rectangles
    rect_a = (0, 0, 10, 10)
    rect_b = (5, 5, 15, 15)
    assert rects_intersect(rect_a, rect_b) is True
    
    # Touching edges
    rect_a = (0, 0, 10, 10)
    rect_b = (10, 0, 20, 10)
    assert rects_intersect(rect_a, rect_b) is False  # Not considered intersecting


def test_bird_hits_boundary():
    """Test bird boundary collision detection."""
    bird = Bird(x=100, y=300, width=30, height=20)
    world_height = 600
    
    # Inside boundary - no collision
    assert bird_hits_boundary(bird, world_height) is False
    
    # Hit bottom boundary
    bird.y = 580  # Just touching bottom
    assert bird_hits_boundary(bird, world_height) is True
    
    # Hit top boundary
    bird.y = 0
    bird.x = 100
    assert bird_hits_boundary(bird, world_height) is True


def test_bird_hits_pipe_upper():
    """Test bird collision with upper pipe."""
    bird = Bird(x=220, y=150, width=30, height=20)
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Bird collides with upper pipe
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_bird_hits_pipe_lower():
    """Test bird collision with lower pipe."""
    bird = Bird(x=220, y=450, width=30, height=20)
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Bird collides with lower pipe
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_bird_misses_pipe():
    """Test bird missing pipe entirely."""
    bird = Bird(x=220, y=300, width=30, height=20)
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Bird passes through gap
    assert bird_hits_pipe(bird, pipe, 600) is False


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
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.alive is True


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    pipe = game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 200
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_without_pipes():
    """Test game step when no pipes exist."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial state
    state = game.get_state()
    assert state['score'] == 0
    assert state['game_over'] is False
    assert state['completed'] is False
    
    # Step the game
    game.step()
    
    # After one step
    state = game.get_state()
    assert state['score'] == 0
    assert state['game_over'] is False
    assert state['completed'] is False
    assert game.bird.y > 300  # Bird should fall due to gravity


def test_game_step_with_collision():
    """Test game step with boundary collision."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Move bird to hit bottom boundary
    game.bird.y = 590
    game.bird.vy = 0
    
    # Step until collision occurs
    game.step()
    
    # Check that game is over and bird is marked as collided
    state = game.get_state()
    assert state['game_over'] is True
    assert game.bird.collided is True


def test_game_flap():
    """Test game flap functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Record initial velocity
    initial_velocity = game.bird.vy
    
    # Flap
    game.flap()
    
    # Check that velocity changed
    assert game.bird.vy == initial_velocity - game.bird.flap_impulse


def test_game_scoring():
    """Test game scoring when bird passes pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    
    # Move bird to pass the pipe
    game.bird.x = 220  # Past the pipe
    game.bird.y = 200  # In the gap
    
    # Step to trigger scoring
    game.step()
    
    # Check that score increased and pipe is marked as scored
    state = game.get_state()
    assert state['score'] == 1
    assert pipe.scored is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and score
    game.add_pipe(x=200, width=50, gap_y=250, gap_size=150)
    game.bird.x = 220
    game.bird.y = 200
    game.step()  # This should score
    
    # Store initial state
    initial_score = game.score
    initial_bird_x = game.bird.x
    initial_bird_y = game.bird.y
    
    # Reset the game
    game.reset()
    
    # Check that everything is reset properly
    assert game.score == 0
    assert game.state == 'running'
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert len(game.pipes) == 0


def test_game_completion():
    """Test game completion when no active pipes remain."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    game.end_when_no_pipes = True
    
    # Add a pipe and move it off-screen
    pipe = game.add_pipe(x=-50, width=50, gap_y=250, gap_size=150)
    
    # Move the pipe further to make it inactive
    pipe.move(1000)
    
    # Step to process pipe removal
    game.step()
    
    # Game should be completed now
    state = game.get_state()
    assert state['completed'] is True