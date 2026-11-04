"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game.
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
    assert bird.alive is True
    assert bird.collided is False
    assert bird.vy == 0.0


def test_bird_flap():
    """Test Bird flap functionality."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    
    # Flap should change velocity
    bird.flap()
    assert bird.vy < initial_velocity
    
    # Flap again
    bird.flap()
    assert bird.vy < initial_velocity


def test_bird_apply_gravity():
    """Test Bird gravity application."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    
    # Apply gravity
    bird.apply_gravity(0.5)
    assert bird.vy == initial_velocity + 0.5


def test_bird_update_position():
    """Test Bird position update based on velocity."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_x, initial_y = bird.x, bird.y
    initial_velocity = bird.vy
    
    # Update position with positive velocity
    bird.vy = 5.0
    bird.update_position()
    assert bird.x == initial_x
    assert bird.y == initial_y + 5.0
    
    # Update position with negative velocity
    bird.vy = -3.0
    bird.update_position()
    assert bird.y == initial_y + 5.0 - 3.0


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
    
    # Move pipe left
    pipe.move(-3.0)
    assert pipe.x == initial_x - 3.0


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
    
    # Upper pipe region (from top to gap_top)
    expected_upper_left = 200
    expected_upper_top = 0
    expected_upper_right = 250
    expected_upper_bottom = 175  # gap_top = 250 - 150/2 = 175
    
    assert upper_rect[0] == expected_upper_left
    assert upper_rect[1] == expected_upper_top
    assert upper_rect[2] == expected_upper_right
    assert upper_rect[3] == expected_upper_bottom
    
    # Lower pipe region (from gap_bottom to bottom)
    expected_lower_left = 200
    expected_lower_top = 425  # gap_bottom = 250 + 150/2 = 325
    expected_lower_right = 250
    expected_lower_bottom = 600
    
    assert lower_rect[0] == expected_lower_left
    assert lower_rect[1] == expected_lower_top
    assert lower_rect[2] == expected_lower_right
    assert lower_rect[3] == expected_lower_bottom


def test_collision_bird_hits_boundary():
    """Test collision detection between bird and boundaries."""
    from flappy_bird_game.collision import bird_hits_boundary
    
    # Bird hitting bottom boundary
    bird = Bird(x=100, y=600, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird hitting top boundary
    bird = Bird(x=100, y=0, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird not hitting boundaries
    bird = Bird(x=100, y=300, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is False


def test_collision_bird_hits_pipe():
    """Test collision detection between bird and pipe."""
    from flappy_bird_game.collision import bird_hits_pipe
    
    # Bird collides with upper pipe
    bird = Bird(x=220, y=150, width=30, height=20)
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird collides with lower pipe
    bird = Bird(x=220, y=450, width=30, height=20)
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird does not collide with pipe
    bird = Bird(x=220, y=300, width=30, height=20)
    pipe = Pipe(x=200, width=50, gap_y=250, gap_size=150)
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_collision_rects_intersect():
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
    rect_b = (5, 5, 10, 10)
    assert rects_intersect(rect_a, rect_b) is True


def test_game_initialization():
    """Test Game initialization."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 3.0
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
    assert game.end_when_no_pipes is False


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


def test_game_step_basic_movement():
    """Test basic game stepping with gravity."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial state
    initial_y = game.bird.y
    initial_velocity = game.bird.vy
    
    # Step the game
    game.step()
    
    # Bird should have fallen due to gravity
    assert game.bird.y > initial_y
    assert game.bird.vy == initial_velocity + 0.5


def test_game_step_with_flap():
    """Test game stepping with bird flap."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Initial state
    initial_velocity = game.bird.vy
    
    # Flap and then step
    game.flap()
    game.step()
    
    # Bird velocity should be reduced by flap impulse
    assert game.bird.vy < initial_velocity


def test_game_step_with_collision():
    """Test game step with bird collision."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe that will cause collision
    game.add_pipe(x=150, width=50, gap_y=300, gap_size=150)
    
    # Move bird to collision position
    game.bird.x = 150
    game.bird.y = 300
    
    # Step until collision occurs
    while game.state == 'running':
        game.step()
    
    # Game should be over
    assert game.state == 'game_over'
    assert game.bird.collided is True


def test_game_scoring():
    """Test game scoring when bird passes pipes."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    pipe = game.add_pipe(x=200, width=50, gap_y=300, gap_size=150)
    
    # Move bird past the pipe
    game.bird.x = 250  # Past the pipe's right edge
    game.bird.y = 300
    
    # Step to trigger scoring
    game.step()
    
    # Score should increase
    assert game.score == 1
    assert pipe.scored is True


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe and score
    game.add_pipe(x=200, width=50, gap_y=300, gap_size=150)
    game.bird.x = 250
    game.step()
    
    # Verify game has changed
    assert game.score == 1
    assert len(game.pipes) == 1
    
    # Reset game
    game.reset()
    
    # Game should be back to initial state
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0.0
    assert game.score == 0
    assert game.state == 'running'
    assert len(game.pipes) == 0


def test_game_get_state():
    """Test game state retrieval."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=3.0)
    
    # Add a pipe
    game.add_pipe(x=200, width=50, gap_y=300, gap_size=150)
    
    state = game.get_state()
    
    assert 'bird' in state
    assert 'pipes' in state
    assert 'score' in state
    assert 'state' in state
    
    # Check bird properties
    assert state['bird']['x'] == game.bird.x
    assert state['bird']['y'] == game.bird.y
    assert state['bird']['vy'] == game.bird.vy
    assert state['bird']['alive'] == game.bird.alive
    
    # Check pipe properties
    assert len(state['pipes']) == 1
    assert state['pipes'][0]['x'] == game.pipes[0].x
    assert state['pipes'][0]['gap_y'] == game.pipes[0].gap_y
    assert state['pipes'][0]['active'] == game.pipes[0].active
    
    # Check other properties
    assert state['score'] == game.score
    assert state['state'] == game.state