"""
Test suite for the Flappy Bird game implementation.
Tests cover core game mechanics including initialization, physics,
collision detection, scoring, and state management.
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
    """Test Bird object initialization and basic properties."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    
    assert bird.x == 100.0
    assert bird.y == 300.0
    assert bird.width == 30
    assert bird.height == 20
    assert bird.alive is True
    assert bird.collided is False
    assert bird.vy == 0.0


def test_bird_flap():
    """Test Bird flap mechanic and velocity change."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    initial_velocity = bird.vy
    
    bird.flap()
    
    # Flap should add positive impulse to velocity
    assert bird.vy == initial_velocity + bird.flap_impulse


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    initial_velocity = bird.vy
    
    bird.apply_gravity(0.5)
    
    # Gravity should decrease velocity (negative acceleration)
    assert bird.vy == initial_velocity - 0.5


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    initial_x, initial_y = bird.x, bird.y
    bird.vy = 5.0
    
    bird.update_position()
    
    # Position should update based on velocity
    assert bird.x == initial_x
    assert bird.y == initial_y + 5.0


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
    bird.vy = 5.0
    bird.alive = False
    bird.collided = True
    
    bird.reset(x=200.0, y=400.0)
    
    assert bird.x == 200.0
    assert bird.y == 400.0
    assert bird.vy == 0.0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe object initialization."""
    pipe = Pipe(x=300.0, width=50, gap_y=250, gap_size=150)
    
    assert pipe.x == 300.0
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe horizontal movement."""
    pipe = Pipe(x=300.0, width=50, gap_y=250, gap_size=150)
    initial_x = pipe.x
    
    pipe.move(-2.0)
    
    assert pipe.x == initial_x - 2.0


def test_pipe_gap_bounds():
    """Test Pipe gap bounds calculation."""
    pipe = Pipe(x=300.0, width=50, gap_y=250, gap_size=150)
    
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 250 - 150 / 2  # 175
    assert gap_bottom == 250 + 150 / 2  # 325


def test_pipe_body_regions():
    """Test Pipe body region calculation."""
    pipe = Pipe(x=300.0, width=50, gap_y=250, gap_size=150)
    
    upper_rect, lower_rect = pipe.body_regions(600)
    
    # Upper pipe region (from top to gap_top)
    assert upper_rect[0] == 300.0  # left
    assert upper_rect[1] == 0.0  # top
    assert upper_rect[2] == 350.0  # right
    assert upper_rect[3] == 175.0  # bottom
    
    # Lower pipe region (from gap_bottom to bottom)
    assert lower_rect[0] == 300.0  # left
    assert lower_rect[1] == 325.0  # top
    assert lower_rect[2] == 350.0  # right
    assert lower_rect[3] == 600.0  # bottom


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
    
    # Touching edges (should not intersect)
    rect_a = (0, 0, 10, 10)
    rect_b = (10, 0, 20, 10)
    assert rects_intersect(rect_a, rect_b) is False


def test_collision_bird_hits_boundary():
    """Test bird boundary collision detection."""
    # Bird above top boundary
    bird = Bird(x=100.0, y=0.0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird below bottom boundary
    bird = Bird(x=100.0, y=600.0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird within boundaries
    bird = Bird(x=100.0, y=300.0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is False


def test_collision_bird_hits_pipe_upper():
    """Test bird collision with upper pipe region."""
    bird = Bird(x=320.0, y=170.0, width=30, height=20)
    pipe = Pipe(x=300.0, width=50, gap_y=250, gap_size=150)
    
    # Bird collides with upper pipe region
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_collision_bird_hits_pipe_lower():
    """Test bird collision with lower pipe region."""
    bird = Bird(x=320.0, y=330.0, width=30, height=20)
    pipe = Pipe(x=300.0, width=50, gap_y=250, gap_size=150)
    
    # Bird collides with lower pipe region
    assert bird_hits_pipe(bird, pipe, 600) is True


def test_collision_bird_misses_pipe():
    """Test bird missing pipe entirely."""
    bird = Bird(x=320.0, y=300.0, width=30, height=20)
    pipe = Pipe(x=300.0, width=50, gap_y=250, gap_size=150)
    
    # Bird passes through gap safely
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_initialization():
    """Test Game object initialization."""
    game = Game(
        world_width=400,
        world_height=600,
        gravity=0.5,
        pipe_speed=2.0
    )
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 2.0
    assert game.bird is not None
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is False


def test_game_add_pipe():
    """Test adding pipes to the game."""
    game = Game(400, 600, 0.5, 2.0)
    
    pipe = game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    assert len(game.pipes) == 1
    assert game.pipes[0] is pipe
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 250
    assert pipe.gap_size == 150


def test_game_step_without_collision():
    """Test game step without collisions."""
    game = Game(400, 600, 0.5, 2.0)
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Initial state
    assert game.state == 'running'
    assert game.score == 0
    assert game.bird.alive is True
    
    # Step forward
    game.step()
    
    # Should still be running
    assert game.state == 'running'
    assert game.score == 0
    assert game.bird.alive is True
    # Pipe should have moved
    assert game.pipes[0].x < 300


def test_game_flap():
    """Test bird flap action."""
    game = Game(400, 600, 0.5, 2.0)
    
    initial_velocity = game.bird.vy
    game.flap()
    
    assert game.bird.vy == initial_velocity + game.bird.flap_impulse


def test_game_boundary_collision():
    """Test game detects boundary collision."""
    game = Game(400, 600, 0.5, 2.0)
    
    # Move bird to top boundary
    game.bird.y = 0.0
    game.bird.vy = 0.0
    
    # Step should trigger collision
    game.step()
    
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_pipe_collision():
    """Test game detects pipe collision."""
    game = Game(400, 600, 0.5, 2.0)
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Position bird to collide with pipe
    game.bird.x = 320.0
    game.bird.y = 170.0
    
    # Step should trigger collision
    game.step()
    
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_scoring():
    """Test game scoring when bird passes pipe."""
    game = Game(400, 600, 0.5, 2.0)
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Move bird past pipe
    game.bird.x = 360.0  # Past the pipe's right edge
    game.bird.y = 300.0
    
    # Step should score
    game.step()
    
    assert game.score == 1
    assert game.pipes[0].scored is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(400, 600, 0.5, 2.0)
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    # Change game state
    game.bird.x = 100.0
    game.bird.y = 100.0
    game.bird.alive = False
    game.score = 5
    game.state = 'game_over'
    
    # Reset the game
    game.reset()
    
    # State should be reset
    assert game.bird.x == 100.0  # Default bird position
    assert game.bird.y == 300.0  # Default bird position
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.score == 0
    assert game.state == 'running'
    assert game.pipes == []


def test_game_get_state():
    """Test game state retrieval."""
    game = Game(400, 600, 0.5, 2.0)
    game.add_pipe(x=300, width=50, gap_y=250, gap_size=150)
    
    state = game.get_state()
    
    expected_keys = {'bird', 'pipes', 'score', 'game_over', 'completed'}
    assert set(state.keys()) >= expected_keys
    
    assert state['bird']['x'] == game.bird.x
    assert state['bird']['y'] == game.bird.y
    assert state['bird']['alive'] == game.bird.alive
    assert state['score'] == game.score
    assert state['game_over'] == (game.state == 'game_over')
    assert state['completed'] == (game.state == 'completed')
    
    # Pipes should be serialized properly
    assert len(state['pipes']) == 1
    assert state['pipes'][0]['x'] == game.pipes[0].x
    assert state['pipes'][0]['gap_y'] == game.pipes[0].gap_y
    assert state['pipes'][0]['active'] == game.pipes[0].active
    assert state['pipes'][0]['scored'] == game.pipes[0].scored