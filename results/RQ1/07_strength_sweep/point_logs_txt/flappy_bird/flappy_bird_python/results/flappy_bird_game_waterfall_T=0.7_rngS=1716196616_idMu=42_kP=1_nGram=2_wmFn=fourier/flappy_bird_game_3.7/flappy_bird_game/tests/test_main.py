"""
Test suite for the Flappy Bird game implementation.
This file tests the deterministic, step-based API of the game.
"""

import pytest
from flappy_bird_game.game import Game
from flappy_bird_game.pipe import Pipe
from flappy_bird_game.bird import Bird
from flappy_bird_game.collision import bird_hits_boundary, bird_hits_pipe, rects_intersect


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
    """Test Bird flap behavior."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    
    # Flap should increase velocity
    bird.flap()
    assert bird.vy == initial_velocity - bird.flap_impulse


def test_bird_apply_gravity():
    """Test Bird apply_gravity method."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_velocity = bird.vy
    
    # Apply gravity should increase velocity
    bird.apply_gravity(0.5)
    assert bird.vy == initial_velocity + 0.5


def test_bird_update_position():
    """Test Bird update_position method."""
    bird = Bird(x=100, y=300, width=30, height=20)
    initial_y = bird.y
    initial_velocity = bird.vy
    
    # Update position should move bird based on velocity
    bird.update_position()
    assert bird.y == initial_y + initial_velocity


def test_bird_bounds():
    """Test Bird bounds calculation."""
    bird = Bird(x=100, y=300, width=30, height=20)
    left, top, right, bottom = bird.bounds()
    
    assert left == 100
    assert top == 300
    assert right == 130
    assert bottom == 320


def test_bird_reset():
    """Test Bird reset method."""
    bird = Bird(x=100, y=300, width=30, height=20)
    bird.vy = 5
    bird.alive = False
    bird.collided = True
    
    # Reset should restore initial state
    bird.reset(x=200, y=400)
    assert bird.x == 200
    assert bird.y == 400
    assert bird.vy == 0
    assert bird.alive is True
    assert bird.collided is False


def test_pipe_initialization():
    """Test Pipe initialization."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    assert pipe.x == 300
    assert pipe.width == 50
    assert pipe.gap_y == 200
    assert pipe.gap_size == 150
    assert pipe.active is True
    assert pipe.scored is False


def test_pipe_move():
    """Test Pipe move method."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    initial_x = pipe.x
    
    # Move pipe left by 2 units
    pipe.move(-2)
    assert pipe.x == initial_x - 2


def test_pipe_gap_bounds():
    """Test Pipe gap_bounds calculation."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    gap_top, gap_bottom = pipe.gap_bounds()
    
    assert gap_top == 200 - 150 / 2  # 125
    assert gap_bottom == 200 + 150 / 2  # 275


def test_pipe_body_regions():
    """Test Pipe body_regions calculation."""
    pipe = Pipe(x=300, width=50, gap_y=200, gap_size=150)
    upper_rect, lower_rect = pipe.body_regions(world_height=600)
    
    # Upper pipe rect: (x, 0, x+width, gap_top)
    expected_upper = (300, 0, 350, 125)
    # Lower pipe rect: (x, gap_bottom, x+width, world_height)
    expected_lower = (300, 275, 350, 600)
    
    assert upper_rect == expected_upper
    assert lower_rect == expected_lower


def test_collision_rects_intersect():
    """Test rectangle intersection logic."""
    # Rectangles that intersect
    rect1 = (0, 0, 10, 10)
    rect2 = (5, 5, 15, 15)
    assert rects_intersect(rect1, rect2) is True
    
    # Rectangles that don't intersect
    rect3 = (0, 0, 5, 5)
    rect4 = (6, 6, 10, 10)
    assert rects_intersect(rect3, rect4) is False
    
    # Rectangles sharing edges don't intersect
    rect5 = (0, 0, 5, 5)
    rect6 = (5, 0, 10, 5)
    assert rects_intersect(rect5, rect6) is False


def test_collision_bird_hits_boundary():
    """Test bird hitting boundaries."""
    # Bird inside bounds
    bird = Bird(x=100, y=300, width=30, height=20)
    assert bird_hits_boundary(bird, 600) is False
    
    # Bird hits top boundary
    bird.y = -10
    assert bird_hits_boundary(bird, 600) is True
    
    # Bird hits bottom boundary
    bird.y = 600
    assert bird_hits_boundary(bird, 600) is True


def test_collision_bird_hits_pipe():
    """Test bird hitting pipes."""
    bird = Bird(x=100, y=300, width=30, height=20)
    pipe = Pipe(x=90, width=50, gap_y=200, gap_size=150)
    
    # Bird hits upper pipe
    bird.y = 100
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird hits lower pipe
    bird.y = 350
    assert bird_hits_pipe(bird, pipe, 600) is True
    
    # Bird passes through pipe gap (no collision)
    bird.y = 200
    assert bird_hits_pipe(bird, pipe, 600) is False


def test_game_initialization():
    """Test Game initialization."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    assert game.world_width == 400
    assert game.world_height == 600
    assert game.gravity == 0.5
    assert game.pipe_speed == 2.0
    assert game.bird is not None
    assert isinstance(game.bird, Bird)
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'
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


def test_game_step_basic_movement():
    """Test basic movement mechanics in a single step."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game.bird.y = 300
    
    # Before step
    initial_bird_y = game.bird.y
    initial_bird_vy = game.bird.vy
    
    # Step game forward
    game.step()
    
    # Bird should fall due to gravity
    assert game.bird.y > initial_bird_y
    assert game.bird.vy > initial_bird_vy


def test_game_step_with_pipe_movement():
    """Test pipe movement during game step."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    pipe = game.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    initial_pipe_x = pipe.x
    
    # Step game forward
    game.step()
    
    # Pipe should move left
    assert pipe.x < initial_pipe_x


def test_game_step_collision_detection():
    """Test collision detection during step."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    # Position bird to collide with ground
    game.bird.y = 600
    
    # Before step
    initial_alive = game.bird.alive
    initial_collided = game.bird.collided
    
    # Step game forward
    game.step()
    
    # Bird should be dead and collided
    assert game.bird.alive is False
    assert game.bird.collided is True
    assert game.state == 'game_over'


def test_game_step_scoring():
    """Test scoring mechanism."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    # Add a pipe and position bird to pass it
    pipe = game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    game.bird.x = 150  # Bird is beyond pipe's x coordinate
    game.bird.y = 200  # Bird is in middle of gap
    
    # Before step
    initial_score = game.score
    initial_pipe_active = pipe.active
    initial_pipe_scored = pipe.scored
    
    # Step game forward
    game.step()
    
    # Score should increase
    assert game.score == initial_score + 1
    # Pipe should be marked as scored
    assert pipe.scored is True
    # Pipe should be marked as inactive
    assert pipe.active is False


def test_game_reset():
    """Test game reset functionality."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    # Add a pipe and score some points
    game.add_pipe(x=100, width=50, gap_y=200, gap_size=150)
    game.bird.x = 150
    game.bird.y = 200
    game.step()  # This should score
    
    # Reset game
    game.reset()
    
    # All game elements should be reset
    assert game.bird.x == 100
    assert game.bird.y == 300
    assert game.bird.vy == 0
    assert game.bird.alive is True
    assert game.bird.collided is False
    assert game.pipes == []
    assert game.score == 0
    assert game.state == 'running'


def test_game_complete_condition():
    """Test game completion condition."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    # Set end_when_no_pipes to True
    game.end_when_no_pipes = True
    
    # No pipes in game
    # Step game forward
    game.step()
    
    # Game should be completed since there are no pipes
    assert game.state == 'completed'


def test_game_get_state():
    """Test get_state returns correct data structure."""
    game = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    state = game.get_state()
    
    # Check required keys
    assert 'score' in state
    assert 'bird' in state
    assert 'pipes' in state
    assert 'state' in state
    
    # Check bird data
    bird_data = state['bird']
    assert 'x' in bird_data
    assert 'y' in bird_data
    assert 'vy' in bird_data
    assert 'alive' in bird_data
    assert 'collided' in bird_data
    
    # Check pipe data
    assert isinstance(state['pipes'], list)
    
    # Check game state
    assert state['state'] in ['running', 'game_over', 'completed']


def test_deterministic_behavior():
    """Test that game behaves deterministically."""
    # Create two identical games and run same sequence of actions
    game1 = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    game2 = Game(world_width=400, world_height=600, gravity=0.5, pipe_speed=2.0)
    
    # Add same pipes to both games
    game1.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    game2.add_pipe(x=300, width=50, gap_y=200, gap_size=150)
    
    # Run same sequence of actions
    game1.flap()
    game2.flap()
    
    # Both should have same bird position
    game1.step()
    game2.step()
    
    # Check that both games are in same state
    state1 = game1.get_state()
    state2 = game2.get_state()
    
    assert state1['bird']['x'] == state2['bird']['x']
    assert state1['bird']['y'] == state2['bird']['y']
    assert state1['bird']['vy'] == state2['bird']['vy']
    assert state1['score'] == state2['score']
    assert state1['state'] == state2['state']